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
public final class tx6 implements dk {
    public g84 F;
    public xp G;
    public xp H;
    public xp I;
    public er4 J;
    public er4 K;
    public er4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final ne3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = pe0.a();
    public final vxb f = new vxb();
    public final txb h = new txb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public tx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        ne3 ne3Var = new ne3();
        this.c = ne3Var;
        ne3Var.d = this;
    }

    public static tx6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new tx6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(xp xpVar) {
        String str;
        if (xpVar != null) {
            String str2 = (String) xpVar.d;
            ne3 ne3Var = this.c;
            synchronized (ne3Var) {
                str = ne3Var.f;
            }
            if (str2.equals(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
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
                    tx6.this.e(build);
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

    public final LogSessionId d() {
        return this.d.getSessionId();
    }

    public final void e(PlaybackMetrics playbackMetrics) {
        this.d.reportPlaybackMetrics(playbackMetrics);
    }

    public final void f(NetworkEvent networkEvent) {
        this.d.reportNetworkEvent(networkEvent);
    }

    public final void g(PlaybackErrorEvent playbackErrorEvent) {
        this.d.reportPlaybackErrorEvent(playbackErrorEvent);
    }

    @Override
    public final void h(hx6 hx6Var) {
        this.N = hx6Var.a;
    }

    public final void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void j(pb3 pb3Var) {
        this.P += pb3Var.g;
        this.Q += pb3Var.e;
    }

    @Override
    public final void k(defpackage.u84 r24, defpackage.o17 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tx6.k(u84, o17):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(wxb wxbVar, t37 t37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (t37Var == null || (b = wxbVar.b(t37Var.a)) == -1) {
            return;
        }
        txb txbVar = this.h;
        int i = 0;
        wxbVar.f(b, txbVar, false);
        int i2 = txbVar.c;
        vxb vxbVar = this.f;
        wxbVar.n(i2, vxbVar);
        yw6 yw6Var = vxbVar.b.b;
        int i3 = 2;
        if (yw6Var != null) {
            int M = hic.M(yw6Var.a, yw6Var.b);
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
        if (vxbVar.l != -9223372036854775807L && !vxbVar.j && !vxbVar.h && !vxbVar.a()) {
            builder.setMediaDurationMillis(hic.i0(vxbVar.l));
        }
        if (!vxbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(ck ckVar, int i, long j) {
        long longValue;
        t37 t37Var = ckVar.d;
        if (t37Var != null) {
            String d = this.c.d(ckVar.b, t37Var);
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

    public final void o(ck ckVar, String str) {
        t37 t37Var = ckVar.d;
        if (t37Var != null && t37Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(ckVar.b, t37Var);
    }

    public final void p(ck ckVar, String str) {
        t37 t37Var = ckVar.d;
        if ((t37Var == null || !t37Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, er4 er4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (er4Var != null) {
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
            String str2 = er4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = er4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = er4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = er4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = er4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = er4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = er4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = er4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = er4Var.d;
            if (str5 != null) {
                String str6 = hic.a;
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
            float f = er4Var.F;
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
                tx6.this.l(build);
            }
        });
    }

    @Override
    public final void s(imc imcVar) {
        xp xpVar = this.G;
        if (xpVar != null) {
            er4 er4Var = (er4) xpVar.c;
            if (er4Var.B == -1) {
                dr4 a = er4Var.a();
                a.z = imcVar.a;
                a.A = imcVar.b;
                this.G = new xp(new er4(a), xpVar.b, (String) xpVar.d);
            }
        }
    }

    @Override
    public final void u(g84 g84Var) {
        this.F = g84Var;
    }

    @Override
    public final void w(ck ckVar, hx6 hx6Var) {
        t37 t37Var = ckVar.d;
        if (t37Var != null) {
            er4 er4Var = hx6Var.c;
            er4Var.getClass();
            int i = hx6Var.d;
            wxb wxbVar = ckVar.b;
            t37Var.getClass();
            xp xpVar = new xp(er4Var, i, this.c.d(wxbVar, t37Var));
            int i2 = hx6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = xpVar;
                        return;
                    }
                } else {
                    this.H = xpVar;
                    return;
                }
            }
            this.G = xpVar;
        }
    }

    @Override
    public final void y(ck ckVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }
}
