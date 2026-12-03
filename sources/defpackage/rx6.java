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
public final class rx6 implements ck {
    public f84 F;
    public wp G;
    public wp H;
    public wp I;
    public cr4 J;
    public cr4 K;
    public cr4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final me3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = oe0.a();
    public final vxb f = new vxb();
    public final txb h = new txb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public rx6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        me3 me3Var = new me3();
        this.c = me3Var;
        me3Var.d = this;
    }

    public static rx6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new rx6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(wp wpVar) {
        String str;
        if (wpVar != null) {
            String str2 = (String) wpVar.d;
            me3 me3Var = this.c;
            synchronized (me3Var) {
                str = me3Var.f;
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
                    rx6.this.e(build);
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
    public final void h(fx6 fx6Var) {
        this.N = fx6Var.a;
    }

    public final void i(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void j(ob3 ob3Var) {
        this.P += ob3Var.g;
        this.Q += ob3Var.e;
    }

    @Override
    public final void k(defpackage.t84 r24, defpackage.m17 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rx6.k(t84, m17):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(wxb wxbVar, r37 r37Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (r37Var == null || (b = wxbVar.b(r37Var.a)) == -1) {
            return;
        }
        txb txbVar = this.h;
        int i = 0;
        wxbVar.f(b, txbVar, false);
        int i2 = txbVar.c;
        vxb vxbVar = this.f;
        wxbVar.n(i2, vxbVar);
        ww6 ww6Var = vxbVar.b.b;
        int i3 = 2;
        if (ww6Var != null) {
            int M = gic.M(ww6Var.a, ww6Var.b);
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
            builder.setMediaDurationMillis(gic.i0(vxbVar.l));
        }
        if (!vxbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(bk bkVar, int i, long j) {
        long longValue;
        r37 r37Var = bkVar.d;
        if (r37Var != null) {
            String d = this.c.d(bkVar.b, r37Var);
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

    public final void o(bk bkVar, String str) {
        r37 r37Var = bkVar.d;
        if (r37Var != null && r37Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(bkVar.b, r37Var);
    }

    public final void p(bk bkVar, String str) {
        r37 r37Var = bkVar.d;
        if ((r37Var == null || !r37Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, cr4 cr4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (cr4Var != null) {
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
            String str2 = cr4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = cr4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = cr4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = cr4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = cr4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = cr4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = cr4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = cr4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = cr4Var.d;
            if (str5 != null) {
                String str6 = gic.a;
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
            float f = cr4Var.F;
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
                rx6.this.l(build);
            }
        });
    }

    @Override
    public final void s(hmc hmcVar) {
        wp wpVar = this.G;
        if (wpVar != null) {
            cr4 cr4Var = (cr4) wpVar.c;
            if (cr4Var.B == -1) {
                br4 a = cr4Var.a();
                a.z = hmcVar.a;
                a.A = hmcVar.b;
                this.G = new wp(new cr4(a), wpVar.b, (String) wpVar.d);
            }
        }
    }

    @Override
    public final void u(f84 f84Var) {
        this.F = f84Var;
    }

    @Override
    public final void w(bk bkVar, fx6 fx6Var) {
        r37 r37Var = bkVar.d;
        if (r37Var != null) {
            cr4 cr4Var = fx6Var.c;
            cr4Var.getClass();
            int i = fx6Var.d;
            wxb wxbVar = bkVar.b;
            r37Var.getClass();
            wp wpVar = new wp(cr4Var, i, this.c.d(wxbVar, r37Var));
            int i2 = fx6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = wpVar;
                        return;
                    }
                } else {
                    this.H = wpVar;
                    return;
                }
            }
            this.G = wpVar;
        }
    }

    @Override
    public final void y(bk bkVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    @Override
    public final void onSeekStarted(bk bkVar) {
    }
}
