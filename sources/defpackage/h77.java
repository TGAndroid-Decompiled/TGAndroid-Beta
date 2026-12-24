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
public final class h77 implements ql {
    public jd4 I;
    public lr J;
    public lr K;
    public lr L;
    public ix4 M;
    public ix4 N;
    public ix4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final ji3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = lg0.a();
    public final vcc f = new vcc();
    public final tcc h = new tcc();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public h77(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ji3 ji3Var = new ji3();
        this.c = ji3Var;
        ji3Var.d = this;
    }

    public static h77 c(Context context) {
        MediaMetricsManager g = wo6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new h77(context, g.createPlaybackSession());
    }

    @Override
    public final void a(w67 w67Var) {
        this.Q = w67Var.a;
    }

    public final boolean b(lr lrVar) {
        String str;
        if (lrVar != null) {
            String str2 = (String) lrVar.d;
            ji3 ji3Var = this.c;
            synchronized (ji3Var) {
                str = ji3Var.f;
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
                    h77.this.f(build);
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
    public final void i(ye3 ye3Var) {
        this.S += ye3Var.g;
        this.T += ye3Var.e;
    }

    public final void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void k(pl plVar, int i, long j) {
        long longValue;
        fd7 fd7Var = plVar.d;
        if (fd7Var != null) {
            String d = this.c.d(plVar.b, fd7Var);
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

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override
    public final void m(l3d l3dVar) {
        lr lrVar = this.J;
        if (lrVar != null) {
            ix4 ix4Var = (ix4) lrVar.c;
            if (ix4Var.B == -1) {
                hx4 a = ix4Var.a();
                a.z = l3dVar.a;
                a.A = l3dVar.b;
                this.J = new lr(new ix4(a), lrVar.b, (String) lrVar.d);
            }
        }
    }

    public final void n(wcc wccVar, fd7 fd7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (fd7Var == null || (b = wccVar.b(fd7Var.a)) == -1) {
            return;
        }
        tcc tccVar = this.h;
        int i = 0;
        wccVar.f(b, tccVar, false);
        int i2 = tccVar.c;
        vcc vccVar = this.f;
        wccVar.n(i2, vccVar);
        n67 n67Var = vccVar.b.b;
        int i3 = 2;
        if (n67Var != null) {
            int O = ayc.O(n67Var.a, n67Var.b);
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
        if (vccVar.l != -9223372036854775807L && !vccVar.j && !vccVar.h && !vccVar.a()) {
            builder.setMediaDurationMillis(ayc.n0(vccVar.l));
        }
        if (!vccVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void o(jd4 jd4Var) {
        this.I = jd4Var;
    }

    public final void p(pl plVar, String str) {
        fd7 fd7Var = plVar.d;
        if (fd7Var != null && fd7Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        n(plVar.b, fd7Var);
    }

    public final void q(pl plVar, String str) {
        fd7 fd7Var = plVar.d;
        if ((fd7Var == null || !fd7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, ix4 ix4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (ix4Var != null) {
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
            String str2 = ix4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = ix4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = ix4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = ix4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = ix4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = ix4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = ix4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = ix4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = ix4Var.d;
            if (str5 != null) {
                String str6 = ayc.a;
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
            float f = ix4Var.F;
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
                h77.this.l(build);
            }
        });
    }

    @Override
    public final void t(pl plVar, w67 w67Var) {
        fd7 fd7Var = plVar.d;
        if (fd7Var != null) {
            ix4 ix4Var = w67Var.c;
            ix4Var.getClass();
            int i = w67Var.d;
            wcc wccVar = plVar.b;
            fd7Var.getClass();
            lr lrVar = new lr(ix4Var, i, this.c.d(wccVar, fd7Var));
            int i2 = w67Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.L = lrVar;
                        return;
                    }
                } else {
                    this.K = lrVar;
                    return;
                }
            }
            this.J = lrVar;
        }
    }

    @Override
    public final void v(pl plVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override
    public final void x(defpackage.ae4 r24, defpackage.bm2 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h77.x(ae4, bm2):void");
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }
}
