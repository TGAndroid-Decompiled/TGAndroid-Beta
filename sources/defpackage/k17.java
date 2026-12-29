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
public final class k17 implements bl {
    public o94 I;
    public wq J;
    public wq K;
    public wq L;
    public et4 M;
    public et4 N;
    public et4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final hf3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pf0.a();
    public final cqe f = new cqe();
    public final aqe h = new aqe();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public k17(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        hf3 hf3Var = new hf3();
        this.c = hf3Var;
        hf3Var.d = this;
    }

    public static k17 e(Context context) {
        MediaMetricsManager g = ej6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new k17(context, g.createPlaybackSession());
    }

    @Override
    public final void a(y07 y07Var) {
        this.Q = y07Var.a;
    }

    @Override
    public final void b(ub3 ub3Var) {
        this.S += ub3Var.g;
        this.T += ub3Var.e;
    }

    public final boolean c(wq wqVar) {
        String str;
        if (wqVar != null) {
            String str2 = (String) wqVar.d;
            hf3 hf3Var = this.c;
            synchronized (hf3Var) {
                str = hf3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d(al alVar, int i, long j) {
        long longValue;
        h77 h77Var = alVar.d;
        if (h77Var != null) {
            String d = this.c.d(alVar.b, h77Var);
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

    public final void f() {
        long longValue;
        long longValue2;
        int i;
        PlaybackMetrics.Builder builder = this.w;
        if (builder != null && this.V) {
            builder.setAudioUnderrunCount(this.U);
            this.w.setVideoFramesDropped(this.S);
            this.w.setVideoFramesPlayed(this.T);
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
                    k17.this.h(build);
                }
            });
        }
        this.w = null;
        this.s = null;
        this.U = 0;
        this.S = 0;
        this.T = 0;
        this.M = null;
        this.N = null;
        this.O = null;
        this.V = false;
    }

    public final LogSessionId g() {
        return this.d.getSessionId();
    }

    public final void h(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final void i(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final void j(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    public final void k(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(dqe dqeVar, h77 h77Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (h77Var == null || (b = dqeVar.b(h77Var.a)) == -1) {
            return;
        }
        aqe aqeVar = this.h;
        int i = 0;
        dqeVar.f(b, aqeVar, false);
        int i2 = aqeVar.c;
        cqe cqeVar = this.f;
        dqeVar.n(i2, cqeVar);
        p07 p07Var = cqeVar.b.b;
        int i3 = 2;
        if (p07Var != null) {
            int O = lbf.O(p07Var.a, p07Var.b);
            if (O != 0) {
                if (O != 1) {
                    if (O != 2) {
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
        if (cqeVar.l != -9223372036854775807L && !cqeVar.j && !cqeVar.h && !cqeVar.a()) {
            builder.setMediaDurationMillis(lbf.n0(cqeVar.l));
        }
        if (!cqeVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void n(ahf ahfVar) {
        wq wqVar = this.J;
        if (wqVar != null) {
            et4 et4Var = (et4) wqVar.c;
            if (et4Var.B == -1) {
                dt4 a = et4Var.a();
                a.z = ahfVar.a;
                a.A = ahfVar.b;
                this.J = new wq(new et4(a), wqVar.b, (String) wqVar.d);
            }
        }
    }

    public final void o(al alVar, String str) {
        h77 h77Var = alVar.d;
        if (h77Var != null && h77Var.c()) {
            return;
        }
        f();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(alVar.b, h77Var);
    }

    public final void p(al alVar, String str) {
        h77 h77Var = alVar.d;
        if ((h77Var == null || !h77Var.c()) && str.equals(this.s)) {
            f();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, et4 et4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (et4Var != null) {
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
            String str2 = et4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = et4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = et4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = et4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = et4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = et4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = et4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = et4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = et4Var.d;
            if (str5 != null) {
                String str6 = lbf.a;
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
            float f = et4Var.F;
            if (f != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.V = true;
        final TrackChangeEvent build = timeSinceCreatedMillis.build();
        this.b.execute(new Runnable() {
            @Override
            public final void run() {
                k17.this.l(build);
            }
        });
    }

    @Override
    public final void s(o94 o94Var) {
        this.I = o94Var;
    }

    @Override
    public final void u(al alVar, y07 y07Var) {
        h77 h77Var = alVar.d;
        if (h77Var != null) {
            et4 et4Var = y07Var.c;
            et4Var.getClass();
            int i = y07Var.d;
            dqe dqeVar = alVar.b;
            h77Var.getClass();
            wq wqVar = new wq(et4Var, i, this.c.d(dqeVar, h77Var));
            int i2 = y07Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.L = wqVar;
                        return;
                    }
                } else {
                    this.K = wqVar;
                    return;
                }
            }
            this.J = wqVar;
        }
    }

    @Override
    public final void w(al alVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override
    public final void x(defpackage.fa4 r24, defpackage.gj2 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k17.x(fa4, gj2):void");
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }
}
