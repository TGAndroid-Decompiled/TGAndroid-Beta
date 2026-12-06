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
public final class jy6 implements jk {
    public j84 F;
    public cq G;
    public cq H;
    public cq I;
    public or4 J;
    public or4 K;
    public or4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final se3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ue0.a();
    public final tzb f = new tzb();
    public final rzb h = new rzb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public jy6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        se3 se3Var = new se3();
        this.c = se3Var;
        se3Var.d = this;
    }

    public static jy6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new jy6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override
    public final void a(xx6 xx6Var) {
        this.N = xx6Var.a;
    }

    public final boolean b(cq cqVar) {
        String str;
        if (cqVar != null) {
            String str2 = (String) cqVar.d;
            se3 se3Var = this.c;
            synchronized (se3Var) {
                str = se3Var.f;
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
                    jy6.this.f(build);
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
    public final void j(tb3 tb3Var) {
        this.P += tb3Var.g;
        this.Q += tb3Var.e;
    }

    @Override
    public final void k(defpackage.x84 r24, defpackage.e27 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jy6.k(x84, e27):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(uzb uzbVar, j47 j47Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (j47Var == null || (b = uzbVar.b(j47Var.a)) == -1) {
            return;
        }
        rzb rzbVar = this.h;
        int i = 0;
        uzbVar.f(b, rzbVar, false);
        int i2 = rzbVar.c;
        tzb tzbVar = this.f;
        uzbVar.n(i2, tzbVar);
        ox6 ox6Var = tzbVar.b.b;
        int i3 = 2;
        if (ox6Var != null) {
            int M = dkc.M(ox6Var.a, ox6Var.b);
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
        if (tzbVar.l != -9223372036854775807L && !tzbVar.j && !tzbVar.h && !tzbVar.a()) {
            builder.setMediaDurationMillis(dkc.i0(tzbVar.l));
        }
        if (!tzbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(ik ikVar, int i, long j) {
        long longValue;
        j47 j47Var = ikVar.d;
        if (j47Var != null) {
            String d = this.c.d(ikVar.b, j47Var);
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

    public final void o(ik ikVar, String str) {
        j47 j47Var = ikVar.d;
        if (j47Var != null && j47Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(ikVar.b, j47Var);
    }

    public final void p(ik ikVar, String str) {
        j47 j47Var = ikVar.d;
        if ((j47Var == null || !j47Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, or4 or4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (or4Var != null) {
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
            String str2 = or4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = or4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = or4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = or4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = or4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = or4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = or4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = or4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = or4Var.d;
            if (str5 != null) {
                String str6 = dkc.a;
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
            float f = or4Var.F;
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
                jy6.this.l(build);
            }
        });
    }

    @Override
    public final void s(foc focVar) {
        cq cqVar = this.G;
        if (cqVar != null) {
            or4 or4Var = (or4) cqVar.c;
            if (or4Var.B == -1) {
                nr4 a = or4Var.a();
                a.z = focVar.a;
                a.A = focVar.b;
                this.G = new cq(new or4(a), cqVar.b, (String) cqVar.d);
            }
        }
    }

    @Override
    public final void u(j84 j84Var) {
        this.F = j84Var;
    }

    @Override
    public final void w(ik ikVar, xx6 xx6Var) {
        j47 j47Var = ikVar.d;
        if (j47Var != null) {
            or4 or4Var = xx6Var.c;
            or4Var.getClass();
            int i = xx6Var.d;
            uzb uzbVar = ikVar.b;
            j47Var.getClass();
            cq cqVar = new cq(or4Var, i, this.c.d(uzbVar, j47Var));
            int i2 = xx6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = cqVar;
                        return;
                    }
                } else {
                    this.H = cqVar;
                    return;
                }
            }
            this.G = cqVar;
        }
    }

    @Override
    public final void y(ik ikVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    @Override
    public final void onSeekStarted(ik ikVar) {
    }
}
