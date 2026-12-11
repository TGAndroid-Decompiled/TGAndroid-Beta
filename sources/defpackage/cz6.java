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
public final class cz6 implements ok {
    public m84 F;
    public jq G;
    public jq H;
    public jq I;
    public sr4 J;
    public sr4 K;
    public sr4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final ve3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = ze0.a();
    public final i0c f = new i0c();
    public final g0c h = new g0c();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public cz6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ve3 ve3Var = new ve3();
        this.c = ve3Var;
        ve3Var.d = this;
    }

    public static cz6 c(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new cz6(context, mediaMetricsManager.createPlaybackSession());
    }

    @Override
    public final void a(qy6 qy6Var) {
        this.N = qy6Var.a;
    }

    public final boolean b(jq jqVar) {
        String str;
        if (jqVar != null) {
            String str2 = (String) jqVar.d;
            ve3 ve3Var = this.c;
            synchronized (ve3Var) {
                str = ve3Var.f;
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
                    cz6.this.f(build);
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
    public final void j(wb3 wb3Var) {
        this.P += wb3Var.g;
        this.Q += wb3Var.e;
    }

    @Override
    public final void k(defpackage.a94 r24, defpackage.w27 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz6.k(a94, w27):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(j0c j0cVar, b57 b57Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (b57Var == null || (b = j0cVar.b(b57Var.a)) == -1) {
            return;
        }
        g0c g0cVar = this.h;
        int i = 0;
        j0cVar.f(b, g0cVar, false);
        int i2 = g0cVar.c;
        i0c i0cVar = this.f;
        j0cVar.n(i2, i0cVar);
        hy6 hy6Var = i0cVar.b.b;
        int i3 = 2;
        if (hy6Var != null) {
            int M = nkc.M(hy6Var.a, hy6Var.b);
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
        if (i0cVar.l != -9223372036854775807L && !i0cVar.j && !i0cVar.h && !i0cVar.a()) {
            builder.setMediaDurationMillis(nkc.i0(i0cVar.l));
        }
        if (!i0cVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(nk nkVar, int i, long j) {
        long longValue;
        b57 b57Var = nkVar.d;
        if (b57Var != null) {
            String d = this.c.d(nkVar.b, b57Var);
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

    public final void o(nk nkVar, String str) {
        b57 b57Var = nkVar.d;
        if (b57Var != null && b57Var.c()) {
            return;
        }
        d();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(nkVar.b, b57Var);
    }

    public final void p(nk nkVar, String str) {
        b57 b57Var = nkVar.d;
        if ((b57Var == null || !b57Var.c()) && str.equals(this.s)) {
            d();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, sr4 sr4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (sr4Var != null) {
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
            String str2 = sr4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = sr4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = sr4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = sr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = sr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = sr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = sr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = sr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = sr4Var.d;
            if (str5 != null) {
                String str6 = nkc.a;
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
            float f = sr4Var.F;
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
                cz6.this.l(build);
            }
        });
    }

    @Override
    public final void s(poc pocVar) {
        jq jqVar = this.G;
        if (jqVar != null) {
            sr4 sr4Var = (sr4) jqVar.c;
            if (sr4Var.B == -1) {
                rr4 a = sr4Var.a();
                a.z = pocVar.a;
                a.A = pocVar.b;
                this.G = new jq(new sr4(a), jqVar.b, (String) jqVar.d);
            }
        }
    }

    @Override
    public final void u(m84 m84Var) {
        this.F = m84Var;
    }

    @Override
    public final void w(nk nkVar, qy6 qy6Var) {
        b57 b57Var = nkVar.d;
        if (b57Var != null) {
            sr4 sr4Var = qy6Var.c;
            sr4Var.getClass();
            int i = qy6Var.d;
            j0c j0cVar = nkVar.b;
            b57Var.getClass();
            jq jqVar = new jq(sr4Var, i, this.c.d(j0cVar, b57Var));
            int i2 = qy6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = jqVar;
                        return;
                    }
                } else {
                    this.H = jqVar;
                    return;
                }
            }
            this.G = jqVar;
        }
    }

    @Override
    public final void y(nk nkVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(nk nkVar) {
    }

    @Override
    public final void onSeekStarted(nk nkVar) {
    }
}
