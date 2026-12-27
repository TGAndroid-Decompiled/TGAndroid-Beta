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
public final class a77 implements ol {
    public cd4 I;
    public jr J;
    public jr K;
    public jr L;
    public cx4 M;
    public cx4 N;
    public cx4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final ai3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ig0.a();
    public final zvd f = new zvd();
    public final xvd h = new xvd();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public a77(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ai3 ai3Var = new ai3();
        this.c = ai3Var;
        ai3Var.d = this;
    }

    public static a77 c(Context context) {
        MediaMetricsManager g = po6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new a77(context, g.createPlaybackSession());
    }

    @Override
    public final void a(p67 p67Var) {
        this.Q = p67Var.a;
    }

    public final boolean b(jr jrVar) {
        String str;
        if (jrVar != null) {
            String str2 = (String) jrVar.d;
            ai3 ai3Var = this.c;
            synchronized (ai3Var) {
                str = ai3Var.f;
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
                    a77.this.f(build);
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
    public final void i(qe3 qe3Var) {
        this.S += qe3Var.g;
        this.T += qe3Var.e;
    }

    @Override
    public final void j(nl nlVar, int i, long j) {
        long longValue;
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null) {
            String d = this.c.d(nlVar.b, xc7Var);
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

    public final void k(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    @Override
    public final void m(rme rmeVar) {
        jr jrVar = this.J;
        if (jrVar != null) {
            cx4 cx4Var = (cx4) jrVar.c;
            if (cx4Var.B == -1) {
                bx4 a = cx4Var.a();
                a.z = rmeVar.a;
                a.A = rmeVar.b;
                this.J = new jr(new cx4(a), jrVar.b, (String) jrVar.d);
            }
        }
    }

    public final void n(awd awdVar, xc7 xc7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (xc7Var == null || (b = awdVar.b(xc7Var.a)) == -1) {
            return;
        }
        xvd xvdVar = this.h;
        int i = 0;
        awdVar.f(b, xvdVar, false);
        int i2 = xvdVar.c;
        zvd zvdVar = this.f;
        awdVar.n(i2, zvdVar);
        g67 g67Var = zvdVar.b.b;
        int i3 = 2;
        if (g67Var != null) {
            int O = ghe.O(g67Var.a, g67Var.b);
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
        if (zvdVar.l != -9223372036854775807L && !zvdVar.j && !zvdVar.h && !zvdVar.a()) {
            builder.setMediaDurationMillis(ghe.n0(zvdVar.l));
        }
        if (!zvdVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void o(cd4 cd4Var) {
        this.I = cd4Var;
    }

    public final void p(nl nlVar, String str) {
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null && xc7Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        n(nlVar.b, xc7Var);
    }

    public final void q(nl nlVar, String str) {
        xc7 xc7Var = nlVar.d;
        if ((xc7Var == null || !xc7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, cx4 cx4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (cx4Var != null) {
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
            String str2 = cx4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = cx4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = cx4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = cx4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = cx4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = cx4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = cx4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = cx4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = cx4Var.d;
            if (str5 != null) {
                String str6 = ghe.a;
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
            float f = cx4Var.F;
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
                a77.this.l(build);
            }
        });
    }

    @Override
    public final void t(nl nlVar, p67 p67Var) {
        xc7 xc7Var = nlVar.d;
        if (xc7Var != null) {
            cx4 cx4Var = p67Var.c;
            cx4Var.getClass();
            int i = p67Var.d;
            awd awdVar = nlVar.b;
            xc7Var.getClass();
            jr jrVar = new jr(cx4Var, i, this.c.d(awdVar, xc7Var));
            int i2 = p67Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.L = jrVar;
                        return;
                    }
                } else {
                    this.K = jrVar;
                    return;
                }
            }
            this.J = jrVar;
        }
    }

    @Override
    public final void v(nl nlVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override
    public final void x(defpackage.td4 r24, defpackage.sl2 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a77.x(td4, sl2):void");
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }
}
