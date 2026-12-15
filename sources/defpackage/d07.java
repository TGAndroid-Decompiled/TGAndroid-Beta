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
public final class d07 implements pk {
    public d94 F;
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
    public final jf3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = af0.a();
    public final k2c f = new k2c();
    public final i2c h = new i2c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public d07(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        jf3 jf3Var = new jf3();
        this.c = jf3Var;
        jf3Var.d = this;
    }

    public static d07 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new d07(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override
    public final void a(rz6 rz6Var) {
        this.N = rz6Var.a;
    }

    public final boolean b(kq kqVar) {
        String str;
        if (kqVar != null) {
            String str2 = (String) kqVar.d;
            jf3 jf3Var = this.c;
            synchronized (jf3Var) {
                str = jf3Var.f;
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
                    d07.this.f(build);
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

    @Override
    public final void i(kc3 kc3Var) {
        this.P += kc3Var.g;
        this.Q += kc3Var.e;
    }

    public final void j(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void k(defpackage.r94 r24, defpackage.x37 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d07.k(r94, x37):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(l2c l2cVar, c67 c67Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (c67Var == null || (b = l2cVar.b(c67Var.a)) == -1) {
            return;
        }
        i2c i2cVar = this.h;
        int i = 0;
        l2cVar.f(b, i2cVar, false);
        int i2 = i2cVar.c;
        k2c k2cVar = this.f;
        l2cVar.n(i2, k2cVar);
        iz6 iz6Var = k2cVar.b.b;
        int i3 = 2;
        if (iz6Var != null) {
            int M = smc.M(iz6Var.a, iz6Var.b);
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
        if (k2cVar.l != -9223372036854775807L && !k2cVar.j && !k2cVar.h && !k2cVar.a()) {
            builder.setMediaDurationMillis(smc.i0(k2cVar.l));
        }
        if (!k2cVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(ok okVar, int i, long j) {
        long longValue;
        c67 c67Var = okVar.d;
        if (c67Var != null) {
            String d = this.c.d(okVar.b, c67Var);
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
        c67 c67Var = okVar.d;
        if (c67Var != null && c67Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(okVar.b, c67Var);
    }

    public final void p(ok okVar, String str) {
        c67 c67Var = okVar.d;
        if ((c67Var == null || !c67Var.c()) && str.equals(this.s)) {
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
                String str6 = smc.a;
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
                d07.this.l(build);
            }
        });
    }

    @Override
    public final void s(uqc uqcVar) {
        kq kqVar = this.G;
        if (kqVar != null) {
            is4 is4Var = (is4) kqVar.c;
            if (is4Var.B == -1) {
                hs4 a = is4Var.a();
                a.z = uqcVar.a;
                a.A = uqcVar.b;
                this.G = new kq(new is4(a), kqVar.b, (String) kqVar.d);
            }
        }
    }

    @Override
    public final void u(d94 d94Var) {
        this.F = d94Var;
    }

    @Override
    public final void w(ok okVar, rz6 rz6Var) {
        c67 c67Var = okVar.d;
        if (c67Var != null) {
            is4 is4Var = rz6Var.c;
            is4Var.getClass();
            int i = rz6Var.d;
            l2c l2cVar = okVar.b;
            c67Var.getClass();
            kq kqVar = new kq(is4Var, i, this.c.d(l2cVar, c67Var));
            int i2 = rz6Var.b;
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
