package defpackage;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.concurrent.Executor;
public final class ey6 implements dk {
    public f84 F;
    public xp G;
    public xp H;
    public xp I;
    public mr4 J;
    public mr4 K;
    public mr4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final me3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pe0.a();
    public final mzb f = new mzb();
    public final kzb h = new kzb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public ey6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        me3 me3Var = new me3();
        this.c = me3Var;
        me3Var.d = this;
    }

    public static ey6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new ey6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override
    public final void a(rx6 rx6Var) {
        this.N = rx6Var.a;
    }

    public final boolean b(xp xpVar) {
        String str;
        if (xpVar != null) {
            String str2 = (String) xpVar.d;
            me3 me3Var = this.c;
            synchronized (me3Var) {
                str = me3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d() {
        long longValue;
        long longValue2;
        int i;
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.S) {
            builder.setAudioUnderrunCount(this.R);
            this.w.setVideoFramesDropped(this.P);
            this.w.setVideoFramesPlayed(this.Q);
            Long l = (Long) this.n.get(this.s);
            PlaybackMetrics.Builder builder2 = this.w;
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            builder2.setNetworkTransferDurationMillis(longValue);
            Long l2 = (Long) this.r.get(this.s);
            PlaybackMetrics.Builder builder3 = this.w;
            if (l2 == null) {
                longValue2 = 0;
            } else {
                longValue2 = l2.longValue();
            }
            builder3.setNetworkBytesRead(longValue2);
            PlaybackMetrics.Builder builder4 = this.w;
            if (l2 != null && l2.longValue() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            builder4.setStreamSource(i);
            final PlaybackMetrics build = this.w.build();
            this.b.execute(new Runnable() {
                @Override
                public final void run() {
                    ey6.this.f(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.R = 0;
        this.P = 0;
        this.Q = 0;
        this.J = null;
        this.K = null;
        this.L = null;
        this.S = false;
    }

    public final LogSessionId e() {
        return this.d.getSessionId();
    }

    public final void f(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final void g(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final void h(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void j(ob3 ob3Var) {
        this.P += ob3Var.g;
        this.Q += ob3Var.e;
    }

    @Override
    public final void k(defpackage.t84 r24, defpackage.y17 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey6.k(t84, y17):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(nzb nzbVar, d47 d47Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (d47Var == null || (b = nzbVar.b(d47Var.a)) == -1) {
            return;
        }
        kzb kzbVar = this.h;
        int i = 0;
        nzbVar.f(b, kzbVar, false);
        int i2 = kzbVar.c;
        mzb mzbVar = this.f;
        nzbVar.n(i2, mzbVar);
        ix6 ix6Var = mzbVar.b.b;
        int i3 = 2;
        if (ix6Var != null) {
            int M = wjc.M(ix6Var.a, ix6Var.b);
            if (M != 0) {
                if (M != 1) {
                    if (M != 2) {
                        i = 1;
                    } else {
                        i = 4;
                    }
                } else {
                    i = 5;
                }
            } else {
                i = 3;
            }
        }
        builder.setStreamType(i);
        if (mzbVar.l != -9223372036854775807L && !mzbVar.j && !mzbVar.h && !mzbVar.a()) {
            builder.setMediaDurationMillis(wjc.i0(mzbVar.l));
        }
        if (!mzbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(ck ckVar, int i, long j) {
        long longValue;
        d47 d47Var = ckVar.d;
        if (d47Var != null) {
            String d = this.c.d(ckVar.b, d47Var);
            HashMap hashMap = this.r;
            Long l = (Long) hashMap.get(d);
            HashMap hashMap2 = this.n;
            Long l2 = (Long) hashMap2.get(d);
            long j2 = 0;
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            hashMap.put(d, Long.valueOf(longValue + j));
            if (l2 != null) {
                j2 = l2.longValue();
            }
            hashMap2.put(d, Long.valueOf(j2 + i));
        }
    }

    public final void o(ck ckVar, String str) {
        d47 d47Var = ckVar.d;
        if (d47Var != null && d47Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(ckVar.b, d47Var);
    }

    public final void p(ck ckVar, String str) {
        d47 d47Var = ckVar.d;
        if ((d47Var == null || !d47Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, mr4 mr4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (mr4Var != null) {
            timeSinceCreatedMillis.setTrackState(1);
            if (i2 != 1) {
                i3 = 3;
                if (i2 != 2) {
                    if (i2 != 3) {
                        i3 = 1;
                    } else {
                        i3 = 4;
                    }
                }
            } else {
                i3 = 2;
            }
            timeSinceCreatedMillis.setTrackChangeReason(i3);
            String str2 = mr4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = mr4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = mr4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = mr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = mr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = mr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = mr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = mr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = mr4Var.d;
            if (str5 != null) {
                String str6 = wjc.a;
                String[] split = str5.split("-", -1);
                String str7 = split[0];
                if (split.length >= 2) {
                    str = split[1];
                } else {
                    str = null;
                }
                Pair create = Pair.create(str7, str);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f = mr4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.S = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                ey6.this.l(build);
            }
        });
    }

    @Override
    public final void s(ync yncVar) {
        xp xpVar = this.G;
        if (xpVar != null) {
            mr4 mr4Var = (mr4) xpVar.c;
            if (mr4Var.B == -1) {
                lr4 a = mr4Var.a();
                a.z = yncVar.a;
                a.A = yncVar.b;
                this.G = new xp(new mr4(a), xpVar.b, (String) xpVar.d);
            }
        }
    }

    @Override
    public final void u(f84 f84Var) {
        this.F = f84Var;
    }

    @Override
    public final void w(ck ckVar, rx6 rx6Var) {
        d47 d47Var = ckVar.d;
        if (d47Var != null) {
            mr4 mr4Var = rx6Var.c;
            mr4Var.getClass();
            int i = rx6Var.d;
            nzb nzbVar = ckVar.b;
            d47Var.getClass();
            xp xpVar = new xp(mr4Var, i, this.c.d(nzbVar, d47Var));
            int i2 = rx6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = xpVar;
                        return;
                    }
                } else {
                    this.H = xpVar;
                    return;
                }
            }
            this.G = xpVar;
        }
    }

    @Override
    public final void y(ck ckVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }
}
