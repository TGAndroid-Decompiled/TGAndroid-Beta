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
public final class s67 implements ql {
    public hd4 I;
    public lr J;
    public lr K;
    public lr L;
    public gx4 M;
    public gx4 N;
    public gx4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final hi3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = lg0.a();
    public final kbc f = new kbc();
    public final ibc h = new ibc();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public s67(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        hi3 hi3Var = new hi3();
        this.c = hi3Var;
        hi3Var.d = this;
    }

    public static s67 c(Context context) {
        MediaMetricsManager g = to6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new s67(context, g.createPlaybackSession());
    }

    @Override
    public final void a(h67 h67Var) {
        this.Q = h67Var.a;
    }

    public final boolean b(lr lrVar) {
        String str;
        if (lrVar != null) {
            String str2 = (String) lrVar.d;
            hi3 hi3Var = this.c;
            synchronized (hi3Var) {
                str = hi3Var.f;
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
                    s67.this.f(build);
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
    public final void i(we3 we3Var) {
        this.S += we3Var.g;
        this.T += we3Var.e;
    }

    public final void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void k(pl plVar, int i, long j) {
        long longValue;
        qc7 qc7Var = plVar.d;
        if (qc7Var != null) {
            String d = this.c.d(plVar.b, qc7Var);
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
    public final void m(a2d a2dVar) {
        lr lrVar = this.J;
        if (lrVar != null) {
            gx4 gx4Var = (gx4) lrVar.c;
            if (gx4Var.B == -1) {
                fx4 a = gx4Var.a();
                a.z = a2dVar.a;
                a.A = a2dVar.b;
                this.J = new lr(new gx4(a), lrVar.b, (String) lrVar.d);
            }
        }
    }

    public final void n(lbc lbcVar, qc7 qc7Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (qc7Var == null || (b = lbcVar.b(qc7Var.a)) == -1) {
            return;
        }
        ibc ibcVar = this.h;
        int i = 0;
        lbcVar.f(b, ibcVar, false);
        int i2 = ibcVar.c;
        kbc kbcVar = this.f;
        lbcVar.n(i2, kbcVar);
        y57 y57Var = kbcVar.b.b;
        int i3 = 2;
        if (y57Var != null) {
            int O = swc.O(y57Var.a, y57Var.b);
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
        if (kbcVar.l != -9223372036854775807L && !kbcVar.j && !kbcVar.h && !kbcVar.a()) {
            builder.setMediaDurationMillis(swc.n0(kbcVar.l));
        }
        if (!kbcVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void o(hd4 hd4Var) {
        this.I = hd4Var;
    }

    public final void p(pl plVar, String str) {
        qc7 qc7Var = plVar.d;
        if (qc7Var != null && qc7Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        n(plVar.b, qc7Var);
    }

    public final void q(pl plVar, String str) {
        qc7 qc7Var = plVar.d;
        if ((qc7Var == null || !qc7Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void r(int i, long j, gx4 gx4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (gx4Var != null) {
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
            String str2 = gx4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = gx4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = gx4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = gx4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = gx4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = gx4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = gx4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = gx4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = gx4Var.d;
            if (str5 != null) {
                String str6 = swc.a;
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
            float f = gx4Var.F;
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
                s67.this.l(build);
            }
        });
    }

    @Override
    public final void t(pl plVar, h67 h67Var) {
        qc7 qc7Var = plVar.d;
        if (qc7Var != null) {
            gx4 gx4Var = h67Var.c;
            gx4Var.getClass();
            int i = h67Var.d;
            lbc lbcVar = plVar.b;
            qc7Var.getClass();
            lr lrVar = new lr(gx4Var, i, this.c.d(lbcVar, qc7Var));
            int i2 = h67Var.b;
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
    public final void x(defpackage.yd4 r24, defpackage.zl2 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s67.x(yd4, zl2):void");
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }
}
