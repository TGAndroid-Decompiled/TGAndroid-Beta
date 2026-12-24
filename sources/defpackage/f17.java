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
public final class f17 implements pk {
    public a94 F;
    public kq G;
    public kq H;
    public kq I;
    public is4 J;
    public is4 K;
    public is4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final ff3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = af0.a();
    public final x4c f = new x4c();
    public final v4c h = new v4c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public f17(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ff3 ff3Var = new ff3();
        this.c = ff3Var;
        ff3Var.d = this;
    }

    public static f17 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new f17(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override
    public final void a(t07 t07Var) {
        this.N = t07Var.a;
    }

    public final boolean b(kq kqVar) {
        String str;
        if (kqVar != null) {
            String str2 = (String) kqVar.d;
            ff3 ff3Var = this.c;
            synchronized (ff3Var) {
                str = ff3Var.f;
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
                    f17.this.f(build);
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
    public final void j(fc3 fc3Var) {
        this.P += fc3Var.g;
        this.Q += fc3Var.e;
    }

    @Override
    public final void k(defpackage.o94 r24, defpackage.a57 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f17.k(o94, a57):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(y4c y4cVar, f77 f77Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (f77Var == null || (b = y4cVar.b(f77Var.a)) == -1) {
            return;
        }
        v4c v4cVar = this.h;
        int i = 0;
        y4cVar.f(b, v4cVar, false);
        int i2 = v4cVar.c;
        x4c x4cVar = this.f;
        y4cVar.n(i2, x4cVar);
        k07 k07Var = x4cVar.b.b;
        int i3 = 2;
        if (k07Var != null) {
            int M = spc.M(k07Var.a, k07Var.b);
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
        if (x4cVar.l != -9223372036854775807L && !x4cVar.j && !x4cVar.h && !x4cVar.a()) {
            builder.setMediaDurationMillis(spc.i0(x4cVar.l));
        }
        if (!x4cVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(ok okVar, int i, long j) {
        long longValue;
        f77 f77Var = okVar.d;
        if (f77Var != null) {
            String d = this.c.d(okVar.b, f77Var);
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

    public final void o(ok okVar, String str) {
        f77 f77Var = okVar.d;
        if (f77Var != null && f77Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(okVar.b, f77Var);
    }

    public final void p(ok okVar, String str) {
        f77 f77Var = okVar.d;
        if ((f77Var == null || !f77Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, is4 is4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (is4Var != null) {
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
            String str2 = is4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = is4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = is4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = is4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = is4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = is4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = is4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = is4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = is4Var.d;
            if (str5 != null) {
                String str6 = spc.a;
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
            float f = is4Var.F;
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
                f17.this.l(build);
            }
        });
    }

    @Override
    public final void s(buc bucVar) {
        kq kqVar = this.G;
        if (kqVar != null) {
            is4 is4Var = (is4) kqVar.c;
            if (is4Var.B == -1) {
                hs4 a = is4Var.a();
                a.z = bucVar.a;
                a.A = bucVar.b;
                this.G = new kq(new is4(a), kqVar.b, (String) kqVar.d);
            }
        }
    }

    @Override
    public final void u(a94 a94Var) {
        this.F = a94Var;
    }

    @Override
    public final void w(ok okVar, t07 t07Var) {
        f77 f77Var = okVar.d;
        if (f77Var != null) {
            is4 is4Var = t07Var.c;
            is4Var.getClass();
            int i = t07Var.d;
            y4c y4cVar = okVar.b;
            f77Var.getClass();
            kq kqVar = new kq(is4Var, i, this.c.d(y4cVar, f77Var));
            int i2 = t07Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = kqVar;
                        return;
                    }
                } else {
                    this.H = kqVar;
                    return;
                }
            }
            this.G = kqVar;
        }
    }

    @Override
    public final void y(ok okVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }
}
