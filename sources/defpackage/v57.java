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
public final class v57 implements qk {
    public dc4 I;
    public lq J;
    public lq K;
    public lq L;
    public ew4 M;
    public ew4 N;
    public ew4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final fh3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = lf0.a();
    public final tac f = new tac();
    public final rac h = new rac();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public v57(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        fh3 fh3Var = new fh3();
        this.c = fh3Var;
        fh3Var.d = this;
    }

    public static v57 c(Context context) {
        MediaMetricsManager g = nn6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new v57(context, g.createPlaybackSession());
    }

    @Override
    public final void a(k57 k57Var) {
        this.Q = k57Var.a;
    }

    public final boolean b(lq lqVar) {
        String str;
        if (lqVar != null) {
            String str2 = (String) lqVar.d;
            fh3 fh3Var = this.c;
            synchronized (fh3Var) {
                str = fh3Var.f;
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
                    v57.this.f(build);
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

    @Override
    public final void i(ud3 ud3Var) {
        this.S += ud3Var.g;
        this.T += ud3Var.e;
    }

    public final void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void k(defpackage.vc4 r24, defpackage.o97 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v57.k(vc4, o97):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override
    public final void m(pk pkVar, int i, long j) {
        long longValue;
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null) {
            String d = this.c.d(pkVar.b, sb7Var);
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

    public final void n(uac uacVar, sb7 sb7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (sb7Var == null || (b = uacVar.b(sb7Var.a)) == -1) {
            return;
        }
        rac racVar = this.h;
        int i = 0;
        uacVar.f(b, racVar, false);
        int i2 = racVar.c;
        tac tacVar = this.f;
        uacVar.n(i2, tacVar);
        b57 b57Var = tacVar.b.b;
        int i3 = 2;
        if (b57Var != null) {
            int O = ovc.O(b57Var.a, b57Var.b);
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
        if (tacVar.l != -9223372036854775807L && !tacVar.j && !tacVar.h && !tacVar.a()) {
            builder.setMediaDurationMillis(ovc.n0(tacVar.l));
        }
        if (!tacVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void o(b1d b1dVar) {
        lq lqVar = this.J;
        if (lqVar != null) {
            ew4 ew4Var = (ew4) lqVar.c;
            if (ew4Var.B == -1) {
                dw4 a = ew4Var.a();
                a.z = b1dVar.a;
                a.A = b1dVar.b;
                this.J = new lq(new ew4(a), lqVar.b, (String) lqVar.d);
            }
        }
    }

    public final void p(pk pkVar, String str) {
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null && sb7Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        n(pkVar.b, sb7Var);
    }

    public final void q(pk pkVar, String str) {
        sb7 sb7Var = pkVar.d;
        if ((sb7Var == null || !sb7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, ew4 ew4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (ew4Var != null) {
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
            String str2 = ew4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = ew4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = ew4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = ew4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = ew4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = ew4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = ew4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ew4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = ew4Var.d;
            if (str5 != null) {
                String str6 = ovc.a;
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
            float f = ew4Var.F;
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
                v57.this.l(build);
            }
        });
    }

    @Override
    public final void t(dc4 dc4Var) {
        this.I = dc4Var;
    }

    @Override
    public final void v(pk pkVar, k57 k57Var) {
        sb7 sb7Var = pkVar.d;
        if (sb7Var != null) {
            ew4 ew4Var = k57Var.c;
            ew4Var.getClass();
            int i = k57Var.d;
            uac uacVar = pkVar.b;
            sb7Var.getClass();
            lq lqVar = new lq(ew4Var, i, this.c.d(uacVar, sb7Var));
            int i2 = k57Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.L = lqVar;
                        return;
                    }
                } else {
                    this.K = lqVar;
                    return;
                }
            }
            this.J = lqVar;
        }
    }

    @Override
    public final void x(pk pkVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }
}
