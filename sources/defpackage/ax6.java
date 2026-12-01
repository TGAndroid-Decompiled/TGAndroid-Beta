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
public final class ax6 implements uj {
    public l74 F;
    public jp G;
    public jp H;
    public jp I;
    public kq4 J;
    public kq4 K;
    public kq4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final td3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = be0.a();
    public final bxb f = new bxb();
    public final zwb h = new zwb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public ax6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        td3 td3Var = new td3();
        this.c = td3Var;
        td3Var.d = this;
    }

    public static ax6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new ax6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(jp jpVar) {
        String str;
        if (jpVar != null) {
            String str2 = (String) jpVar.d;
            td3 td3Var = this.c;
            synchronized (td3Var) {
                str = td3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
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
                    ax6.this.e(build);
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

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final void g(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override
    public final void h(nw6 nw6Var) {
        this.N = nw6Var.a;
    }

    public final void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void j(va3 va3Var) {
        this.P += va3Var.g;
        this.Q += va3Var.e;
    }

    @Override
    public final void k(defpackage.z74 r24, defpackage.u07 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ax6.k(z74, u07):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(cxb cxbVar, z27 z27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (z27Var == null || (b = cxbVar.b(z27Var.a)) == -1) {
            return;
        }
        zwb zwbVar = this.h;
        int i = 0;
        cxbVar.f(b, zwbVar, false);
        int i2 = zwbVar.c;
        bxb bxbVar = this.f;
        cxbVar.n(i2, bxbVar);
        ew6 ew6Var = bxbVar.b.b;
        int i3 = 2;
        if (ew6Var != null) {
            int M = jhc.M(ew6Var.a, ew6Var.b);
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
        if (bxbVar.l != -9223372036854775807L && !bxbVar.j && !bxbVar.h && !bxbVar.a()) {
            builder.setMediaDurationMillis(jhc.i0(bxbVar.l));
        }
        if (!bxbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(tj tjVar, int i, long j) {
        long longValue;
        z27 z27Var = tjVar.d;
        if (z27Var != null) {
            String d = this.c.d(tjVar.b, z27Var);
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

    public final void o(tj tjVar, String str) {
        z27 z27Var = tjVar.d;
        if (z27Var != null && z27Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(tjVar.b, z27Var);
    }

    public final void p(tj tjVar, String str) {
        z27 z27Var = tjVar.d;
        if ((z27Var == null || !z27Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, kq4 kq4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (kq4Var != null) {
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
            String str2 = kq4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = kq4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = kq4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = kq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = kq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = kq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = kq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = kq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = kq4Var.d;
            if (str5 != null) {
                String str6 = jhc.a;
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
            float f = kq4Var.F;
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
                ax6.this.l(build);
            }
        });
    }

    @Override
    public final void s(klc klcVar) {
        jp jpVar = this.G;
        if (jpVar != null) {
            kq4 kq4Var = (kq4) jpVar.c;
            if (kq4Var.B == -1) {
                jq4 a = kq4Var.a();
                a.z = klcVar.a;
                a.A = klcVar.b;
                this.G = new jp(new kq4(a), jpVar.b, (String) jpVar.d);
            }
        }
    }

    @Override
    public final void u(l74 l74Var) {
        this.F = l74Var;
    }

    @Override
    public final void w(tj tjVar, nw6 nw6Var) {
        z27 z27Var = tjVar.d;
        if (z27Var != null) {
            kq4 kq4Var = nw6Var.c;
            kq4Var.getClass();
            int i = nw6Var.d;
            cxb cxbVar = tjVar.b;
            z27Var.getClass();
            jp jpVar = new jp(kq4Var, i, this.c.d(cxbVar, z27Var));
            int i2 = nw6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = jpVar;
                        return;
                    }
                } else {
                    this.H = jpVar;
                    return;
                }
            }
            this.G = jpVar;
        }
    }

    @Override
    public final void y(tj tjVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(tj tjVar) {
    }

    @Override
    public final void onSeekStarted(tj tjVar) {
    }
}
