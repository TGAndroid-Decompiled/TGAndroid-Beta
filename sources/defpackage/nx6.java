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
public final class nx6 implements dl {
    public n74 I;
    public yq J;
    public yq K;
    public yq L;
    public qq4 M;
    public qq4 N;
    public qq4 O;
    public boolean P;
    public byte Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final Context a;
    public final pd3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = jf0.a();
    public final yye f = new yye();
    public final wye h = new wye();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte H = 0;

    public nx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        pd3 pd3Var = new pd3();
        this.c = pd3Var;
        pd3Var.d = this;
    }

    public static nx6 e(Context context) {
        MediaMetricsManager g = qf6.g(context.getSystemService("media_metrics"));
        if (g == null) {
            return null;
        }
        return new nx6(context, g.createPlaybackSession());
    }

    @Override
    public final void a(ax6 ax6Var) {
        this.Q = ax6Var.a;
    }

    @Override
    public final void b(fa3 fa3Var) {
        this.S += fa3Var.g;
        this.T += fa3Var.e;
    }

    @Override
    public final void c(cl clVar, int i, long j) {
        long longValue;
        k37 k37Var = clVar.d;
        if (k37Var != null) {
            String d = this.c.d(clVar.b, k37Var);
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

    public final boolean d(yq yqVar) {
        String str;
        if (yqVar != null) {
            String str2 = (String) yqVar.d;
            pd3 pd3Var = this.c;
            synchronized (pd3Var) {
                str = pd3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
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
                    nx6.this.h(build);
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

    public final void m(zye zyeVar, k37 k37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (k37Var == null || (b = zyeVar.b(k37Var.a)) == -1) {
            return;
        }
        wye wyeVar = this.h;
        int i = 0;
        zyeVar.f(b, wyeVar, false);
        int i2 = wyeVar.c;
        yye yyeVar = this.f;
        zyeVar.n(i2, yyeVar);
        sw6 sw6Var = yyeVar.b.b;
        int i3 = 2;
        if (sw6Var != null) {
            int O = pjf.O(sw6Var.a, sw6Var.b);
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
        if (yyeVar.l != -9223372036854775807L && !yyeVar.j && !yyeVar.h && !yyeVar.a()) {
            builder.setMediaDurationMillis(pjf.n0(yyeVar.l));
        }
        if (!yyeVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.V = true;
    }

    @Override
    public final void n(dpf dpfVar) {
        yq yqVar = this.J;
        if (yqVar != null) {
            qq4 qq4Var = (qq4) yqVar.c;
            if (qq4Var.B == -1) {
                pq4 a = qq4Var.a();
                a.z = dpfVar.a;
                a.A = dpfVar.b;
                this.J = new yq(new qq4(a), yqVar.b, (String) yqVar.d);
            }
        }
    }

    public final void o(cl clVar, String str) {
        k37 k37Var = clVar.d;
        if (k37Var != null && k37Var.c()) {
            return;
        }
        f();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(clVar.b, k37Var);
    }

    public final void p(cl clVar, String str) {
        k37 k37Var = clVar.d;
        if ((k37Var == null || !k37Var.c()) && str.equals(this.s)) {
            f();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, qq4 qq4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (qq4Var != null) {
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
            String str2 = qq4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = qq4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = qq4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = qq4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = qq4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = qq4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = qq4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = qq4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = qq4Var.d;
            if (str5 != null) {
                String str6 = pjf.a;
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
            float f = qq4Var.F;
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
                nx6.this.l(build);
            }
        });
    }

    @Override
    public final void s(n74 n74Var) {
        this.I = n74Var;
    }

    @Override
    public final void u(cl clVar, ax6 ax6Var) {
        k37 k37Var = clVar.d;
        if (k37Var != null) {
            qq4 qq4Var = ax6Var.c;
            qq4Var.getClass();
            int i = ax6Var.d;
            zye zyeVar = clVar.b;
            k37Var.getClass();
            yq yqVar = new yq(qq4Var, i, this.c.d(zyeVar, k37Var));
            int i2 = ax6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.L = yqVar;
                        return;
                    }
                } else {
                    this.K = yqVar;
                    return;
                }
            }
            this.J = yqVar;
        }
    }

    @Override
    public final void w(cl clVar, int i) {
        if (i == 1) {
            this.P = true;
        }
        this.x = i;
    }

    @Override
    public final void y(defpackage.e84 r24, defpackage.uh2 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx6.y(e84, uh2):void");
    }

    @Override
    public final void onRenderedFirstFrame(cl clVar) {
    }

    @Override
    public final void onSeekStarted(cl clVar) {
    }
}
