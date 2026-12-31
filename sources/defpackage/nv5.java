package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.Surface;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;
public final class nv5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public nv5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                pv5 pv5Var = (pv5) this.b;
                if (pv5Var.M == null && surfaceTexture != null) {
                    pv5Var.M = new ov5(pv5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    pv5Var.M.postRunnable(new u65(this, (byte) 27));
                    ov5 ov5Var = pv5Var.M;
                    ov5Var.postRunnable(ov5Var.x);
                    return;
                }
                return;
            case 1:
                tj8 tj8Var = (tj8) this.b;
                EglRenderer eglRenderer = tj8Var.a;
                if (!tj8Var.c && tj8Var.b != surfaceTexture) {
                    tj8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                jr9 jr9Var = (jr9) this.b;
                mr9 mr9Var = jr9Var.j;
                mr9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = jr9Var.n;
                if (jr9Var.V && handler != null && jr9Var.c.isAvailable()) {
                    handler.post(new xq9(jr9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                ev9 ev9Var = (ev9) this.b;
                ev9Var.u0 = new Surface(surfaceTexture);
                ev9Var.v();
                return;
            case 4:
                rsa rsaVar = (rsa) this.b;
                if (rsaVar.f == null) {
                    qsa qsaVar = new qsa(rsaVar, surfaceTexture, i, i2, new psa(rsaVar, (byte) 1));
                    rsaVar.f = qsaVar;
                    qsaVar.start();
                    return;
                }
                return;
            case 5:
                ((due) this.b).c.a(surfaceTexture, true);
                return;
            case 6:
                final jue jueVar = (jue) this.b;
                ArrayList arrayList = jueVar.c;
                hue hueVar = jueVar.a;
                if (hueVar != null) {
                    hueVar.g();
                    jueVar.a = null;
                }
                hue hueVar2 = new hue(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jue jueVar2 = jueVar;
                        switch (b) {
                            case 0:
                                jueVar2.invalidate();
                                return;
                            default:
                                Boolean bool = jue.f;
                                Runnable runnable = jueVar2.d;
                                if (runnable != null) {
                                    jueVar2.e = true;
                                    jueVar2.d = null;
                                    jue.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        jue jueVar2 = jueVar;
                        switch (b) {
                            case 0:
                                jueVar2.invalidate();
                                return;
                            default:
                                Boolean bool = jue.f;
                                Runnable runnable = jueVar2.d;
                                if (runnable != null) {
                                    jueVar2.e = true;
                                    jueVar2.d = null;
                                    jue.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                jueVar.a = hueVar2;
                hueVar2.a = k44.l(jueVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        iue iueVar = (iue) arrayList.get(i3);
                        Bitmap bitmap = iueVar.e;
                        if (bitmap != null) {
                            jueVar.a.c(iueVar.f, bitmap, iueVar.c, iueVar.d);
                        } else {
                            ArrayList arrayList2 = iueVar.b;
                            hue hueVar3 = jueVar.a;
                            if (arrayList2 != null) {
                                hueVar3.d(arrayList2, iueVar.d);
                            } else {
                                hueVar3.b(iueVar.g, iueVar.a, iueVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(jueVar.b);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        switch (this.a) {
            case 0:
                pv5 pv5Var = (pv5) this.b;
                ov5 ov5Var = pv5Var.M;
                if (ov5Var != null) {
                    ov5Var.postRunnable(new u65(ov5Var, (byte) 29));
                    pv5Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                mr9 mr9Var = ((jr9) this.b).j;
                mr9Var.b("preview surface destroyed: active=" + ((jr9) this.b).V + ", stopping=" + ((jr9) this.b).Z);
                if (((jr9) this.b).V && !((jr9) this.b).Z) {
                    ((jr9) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                ev9 ev9Var = (ev9) this.b;
                Surface surface = ev9Var.u0;
                ev9Var.u0 = null;
                nd6 nd6Var = new nd6(surface, surfaceTexture, (byte) 3);
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (ev9Var.v0 && sharedInstance != null) {
                    ev9Var.v0 = false;
                    sharedInstance.setRtmpStreamVideoOutput(null, nd6Var);
                } else {
                    ev9Var.v0 = false;
                    nd6Var.run();
                }
                return false;
            case 4:
                qsa qsaVar = ((rsa) this.b).f;
                if (qsaVar != null) {
                    qsaVar.a = false;
                    ((rsa) this.b).f = null;
                }
                return true;
            case 5:
                ThreadUtils.checkIsOnMainThread();
                ((due) this.b).c.f(null, true);
                return false;
            case 6:
                jue jueVar = (jue) this.b;
                hue hueVar = jueVar.a;
                if (hueVar != null) {
                    hueVar.g();
                    jueVar.a = null;
                }
                Runnable runnable = jueVar.d;
                if (runnable != null) {
                    jueVar.d = null;
                    jue.b(runnable);
                }
                return false;
            default:
                n7g n7gVar = (n7g) this.b;
                TextureView textureView = n7gVar.d;
                if (!n7gVar.W) {
                    return true;
                }
                if (n7gVar.d0) {
                    n7gVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                n7gVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((pv5) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                tj8 tj8Var = (tj8) this.b;
                if (i > 0 && i2 > 0) {
                    tj8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                jr9 jr9Var = (jr9) this.b;
                mr9 mr9Var = jr9Var.j;
                mr9Var.b("preview surface size changed: view=" + i + "x" + i2);
                jr9Var.f0();
                return;
            case 3:
                return;
            case 4:
                qsa qsaVar = ((rsa) this.b).f;
                if (qsaVar != null) {
                    synchronized (qsaVar.e) {
                        qsaVar.f = true;
                        qsaVar.h = i;
                        qsaVar.n = i2;
                    }
                    return;
                }
                return;
            case 5:
                return;
            case 6:
                hue hueVar = ((jue) this.b).a;
                if (hueVar != null && (handler = hueVar.getHandler()) != null && hueVar.b.get()) {
                    handler.sendMessage(handler.obtainMessage(1, i, i2));
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        long j;
        long j2;
        long j3;
        float f;
        Object valueOf;
        String str;
        switch (this.a) {
            case 0:
            case 1:
                return;
            case 2:
                zr9 zr9Var = ((jr9) this.b).v;
                if (zr9Var != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = zr9Var.I1;
                    if (j4 != 0 && timestamp >= j4) {
                        zr9Var.J1 = true;
                    }
                    if (zr9Var.D1) {
                        zr9Var.Q1++;
                        if (timestamp != zr9Var.S1) {
                            zr9Var.R1++;
                        }
                        zr9Var.S1 = timestamp;
                    }
                }
                if (((jr9) this.b).Y) {
                    ((jr9) this.b).Y = false;
                    mr9 mr9Var = ((jr9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((jr9) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(jr9.y(((jr9) this.b).J0));
                    mr9Var.b(sb.toString());
                    kt9 kt9Var = (kt9) ((jr9) this.b).k.b;
                    Handler handler = kt9Var.i;
                    lh3 lh3Var = kt9Var.d;
                    Objects.requireNonNull(lh3Var);
                    handler.post(new bt9(lh3Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                jr9 jr9Var = (jr9) this.b;
                if (!jr9Var.C1 && jr9Var.e0) {
                    jr9 jr9Var2 = (jr9) this.b;
                    jr9Var2.C1 = true;
                    kt9 kt9Var2 = (kt9) jr9Var2.k.b;
                    Handler handler2 = kt9Var2.i;
                    lh3 lh3Var2 = kt9Var2.d;
                    Objects.requireNonNull(lh3Var2);
                    handler2.post(new bt9(lh3Var2, (byte) 1));
                }
                jr9 jr9Var3 = (jr9) this.b;
                if (jr9Var3.K0 == 0) {
                    jr9Var3.K0 = elapsedRealtimeNanos;
                    mr9 mr9Var2 = jr9Var3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((jr9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((jr9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    iu5 iu5Var = ((jr9) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(iu5Var.getWidth(), iu5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((jr9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((jr9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((jr9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((jr9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((jr9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((jr9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    mr9Var2.b(sb2.toString());
                }
                jr9 jr9Var4 = (jr9) this.b;
                long j5 = jr9Var4.M0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    jr9Var4.O0++;
                    jr9Var4.P0 += j6;
                    j2 = 1;
                    double d = j6;
                    jr9Var4.Q0 = (d * d) + jr9Var4.Q0;
                    long j7 = jr9Var4.R0;
                    if (j7 == 0 || j6 < j7) {
                        jr9Var4.R0 = j6;
                    }
                    jr9Var4.S0 = Math.max(jr9Var4.S0, j6);
                    if (j6 > 50000000) {
                        jr9Var4.T0++;
                    }
                    if (j6 > 100000000) {
                        jr9Var4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                jr9 jr9Var5 = (jr9) this.b;
                jr9Var5.M0 = elapsedRealtimeNanos;
                long j8 = jr9Var5.N0;
                if (timestamp2 > j8) {
                    if (jr9Var5.W0 == j) {
                        jr9Var5.W0 = timestamp2;
                    }
                    jr9Var5.X0 = timestamp2;
                    jr9Var5.V0 += j2;
                } else if (j8 != j) {
                    jr9Var5.Y0 += j2;
                }
                jr9Var5.N0 = timestamp2;
                jr9Var5.L0 += j2;
                if (elapsedRealtimeNanos - jr9Var5.K0 >= 5000000000L) {
                    iu5 iu5Var2 = jr9Var5.c;
                    long j9 = jr9Var5.X0 - jr9Var5.W0;
                    if (j9 > j) {
                        long j10 = jr9Var5.V0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            jr9Var5.j.b("preview frame delivery: callbackFps=" + ((((float) jr9Var5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + jr9.d(jr9Var5.P0, jr9Var5.O0) + ", min=" + (((float) jr9Var5.R0) / 1000000.0f) + ", max=" + (((float) jr9Var5.S0) / 1000000.0f) + ", jitter=" + jr9.Y(jr9Var5.Q0, jr9Var5.P0, jr9Var5.O0) + "}, gaps={over50ms=" + jr9Var5.T0 + ", over100ms=" + jr9Var5.U0 + "}, nonMonotonicTimestamps=" + jr9Var5.Y0 + ", viewState={shown=" + iu5Var2.isShown() + ", alpha=" + iu5Var2.getAlpha() + ", windowVisibility=" + iu5Var2.getWindowVisibility() + "}");
                            jr9Var5.T();
                            jr9Var5.K0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    jr9Var5.j.b("preview frame delivery: callbackFps=" + ((((float) jr9Var5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + jr9.d(jr9Var5.P0, jr9Var5.O0) + ", min=" + (((float) jr9Var5.R0) / 1000000.0f) + ", max=" + (((float) jr9Var5.S0) / 1000000.0f) + ", jitter=" + jr9.Y(jr9Var5.Q0, jr9Var5.P0, jr9Var5.O0) + "}, gaps={over50ms=" + jr9Var5.T0 + ", over100ms=" + jr9Var5.U0 + "}, nonMonotonicTimestamps=" + jr9Var5.Y0 + ", viewState={shown=" + iu5Var2.isShown() + ", alpha=" + iu5Var2.getAlpha() + ", windowVisibility=" + iu5Var2.getWindowVisibility() + "}");
                    jr9Var5.T();
                    jr9Var5.K0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
                ev9 ev9Var = (ev9) this.b;
                if (!ev9Var.x0) {
                    ev9Var.x0 = true;
                    pm.r(ev9Var.P0);
                    ev9Var.w.setVisibility(8);
                    ev9Var.x.setVisibility(8);
                    ev9Var.p();
                    ev9Var.j();
                    return;
                }
                return;
            case 4:
            case 5:
            case 6:
                return;
            default:
                n7g n7gVar = (n7g) this.b;
                if (n7gVar.r == 1) {
                    n7gVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    n7gVar.n.invalidate();
                    return;
                }
                return;
        }
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void i(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void d(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
