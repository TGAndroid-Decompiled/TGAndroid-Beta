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
public final class cw6 implements vj {
    public p64 F;
    public kp G;
    public kp H;
    public kp I;
    public np4 J;
    public np4 K;
    public np4 L;
    public boolean M;
    public byte N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public boolean S;
    public final Context a;
    public final zc3 c;
    public final PlaybackSession d;
    public String s;
    public PlaybackMetrics.Builder w;
    public byte x;
    public final Executor b = rd0.a();
    public final wvb f = new wvb();
    public final uvb h = new uvb();
    public final HashMap r = new HashMap();
    public final HashMap n = new HashMap();
    public final long e = SystemClock.elapsedRealtime();
    public byte y = 0;
    public byte E = 0;

    public cw6(Context context, PlaybackSession playbackSession) {
        this.a = context.getApplicationContext();
        this.d = playbackSession;
        zc3 zc3Var = new zc3();
        this.c = zc3Var;
        zc3Var.d = this;
    }

    public static cw6 b(Context context) {
        MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
        if (mediaMetricsManager == null) {
            return null;
        }
        return new cw6(context, mediaMetricsManager.createPlaybackSession());
    }

    public final boolean a(kp kpVar) {
        String str;
        if (kpVar != null) {
            String str2 = (String) kpVar.d;
            zc3 zc3Var = this.c;
            synchronized (zc3Var) {
                str = zc3Var.f;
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
                    cw6.this.e(build);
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

    public final void h(PlaybackStateEvent playbackStateEvent) {
        this.d.reportPlaybackStateEvent(playbackStateEvent);
    }

    @Override
    public final void i(pv6 pv6Var) {
        this.N = pv6Var.a;
    }

    @Override
    public final void j(ba3 ba3Var) {
        this.P += ba3Var.g;
        this.Q += ba3Var.e;
    }

    @Override
    public final void k(defpackage.d74 r24, defpackage.vz6 r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw6.k(d74, vz6):void");
    }

    public final void l(TrackChangeEvent trackChangeEvent) {
        this.d.reportTrackChangeEvent(trackChangeEvent);
    }

    public final void m(xvb xvbVar, a27 a27Var) {
        int b;
        PlaybackMetrics.Builder builder = this.w;
        if (a27Var == null || (b = xvbVar.b(a27Var.a)) == -1) {
            return;
        }
        uvb uvbVar = this.h;
        int i = 0;
        xvbVar.f(b, uvbVar, false);
        int i2 = uvbVar.c;
        wvb wvbVar = this.f;
        xvbVar.n(i2, wvbVar);
        gv6 gv6Var = wvbVar.b.b;
        int i3 = 2;
        if (gv6Var != null) {
            int M = egc.M(gv6Var.a, gv6Var.b);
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
        if (wvbVar.l != -9223372036854775807L && !wvbVar.j && !wvbVar.h && !wvbVar.a()) {
            builder.setMediaDurationMillis(egc.i0(wvbVar.l));
        }
        if (!wvbVar.a()) {
            i3 = 1;
        }
        builder.setPlaybackType(i3);
        this.S = true;
    }

    @Override
    public final void n(uj ujVar, int i, long j) {
        long longValue;
        a27 a27Var = ujVar.d;
        if (a27Var != null) {
            String d = this.c.d(ujVar.b, a27Var);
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

    public final void o(uj ujVar, String str) {
        a27 a27Var = ujVar.d;
        if (a27Var != null && a27Var.c()) {
            return;
        }
        c();
        this.s = str;
        this.w = new PlaybackMetrics.Builder().setPlayerName("AndroidXMedia3").setPlayerVersion("1.11.1");
        m(ujVar.b, a27Var);
    }

    public final void p(uj ujVar, String str) {
        a27 a27Var = ujVar.d;
        if ((a27Var == null || !a27Var.c()) && str.equals(this.s)) {
            c();
        }
        this.n.remove(str);
        this.r.remove(str);
    }

    public final void q(int i, long j, np4 np4Var, int i2) {
        int i3;
        String str;
        TrackChangeEvent.Builder timeSinceCreatedMillis = new TrackChangeEvent.Builder(i).setTimeSinceCreatedMillis(j - this.e);
        if (np4Var != null) {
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
            String str2 = np4Var.s;
            if (str2 != null) {
                timeSinceCreatedMillis.setContainerMimeType(str2);
            }
            String str3 = np4Var.t;
            if (str3 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str3);
            }
            String str4 = np4Var.l;
            if (str4 != null) {
                timeSinceCreatedMillis.setCodecName(str4);
            }
            int i4 = np4Var.k;
            if (i4 != -1) {
                timeSinceCreatedMillis.setBitrate(i4);
            }
            int i5 = np4Var.A;
            if (i5 != -1) {
                timeSinceCreatedMillis.setWidth(i5);
            }
            int i6 = np4Var.B;
            if (i6 != -1) {
                timeSinceCreatedMillis.setHeight(i6);
            }
            int i7 = np4Var.N;
            if (i7 != -1) {
                timeSinceCreatedMillis.setChannelCount(i7);
            }
            int i8 = np4Var.P;
            if (i8 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i8);
            }
            String str5 = np4Var.d;
            if (str5 != null) {
                String str6 = egc.a;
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
            float f = np4Var.F;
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
                cw6.this.l(build);
            }
        });
    }

    @Override
    public final void s(fkc fkcVar) {
        kp kpVar = this.G;
        if (kpVar != null) {
            np4 np4Var = (np4) kpVar.c;
            if (np4Var.B == -1) {
                mp4 a = np4Var.a();
                a.z = fkcVar.a;
                a.A = fkcVar.b;
                this.G = new kp(new np4(a), kpVar.b, (String) kpVar.d);
            }
        }
    }

    @Override
    public final void u(p64 p64Var) {
        this.F = p64Var;
    }

    @Override
    public final void w(uj ujVar, pv6 pv6Var) {
        a27 a27Var = ujVar.d;
        if (a27Var != null) {
            np4 np4Var = pv6Var.c;
            np4Var.getClass();
            int i = pv6Var.d;
            xvb xvbVar = ujVar.b;
            a27Var.getClass();
            kp kpVar = new kp(np4Var, i, this.c.d(xvbVar, a27Var));
            int i2 = pv6Var.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            return;
                        }
                        this.I = kpVar;
                        return;
                    }
                } else {
                    this.H = kpVar;
                    return;
                }
            }
            this.G = kpVar;
        }
    }

    @Override
    public final void y(uj ujVar, int i) {
        if (i == 1) {
            this.M = true;
        }
        this.x = i;
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }
}
