package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.TextureView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.webrtc.EglRenderer;
import org.webrtc.ThreadUtils;
public final class aw5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public aw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                cw5 cw5Var = (cw5) this.b;
                if (cw5Var.J == null && surfaceTexture != null) {
                    cw5Var.J = new bw5(cw5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    cw5Var.J.postRunnable(new xc5(this, (byte) 19));
                    bw5 bw5Var = cw5Var.J;
                    bw5Var.postRunnable(bw5Var.x);
                    return;
                }
                return;
            case 1:
                xk8 xk8Var = (xk8) this.b;
                EglRenderer eglRenderer = xk8Var.a;
                if (!xk8Var.c && xk8Var.b != surfaceTexture) {
                    xk8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                fu9 fu9Var = (fu9) this.b;
                ju9 ju9Var = fu9Var.j;
                ju9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = fu9Var.n;
                if (fu9Var.U && handler != null && fu9Var.c.isAvailable()) {
                    handler.post(new ut9(fu9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                rwa rwaVar = (rwa) this.b;
                if (rwaVar.f == null) {
                    qwa qwaVar = new qwa(rwaVar, surfaceTexture, i, i2, new pwa(rwaVar, (byte) 1));
                    rwaVar.f = qwaVar;
                    qwaVar.start();
                    return;
                }
                return;
            case 4:
                ((mub) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final tub tubVar = (tub) this.b;
                ArrayList arrayList = tubVar.c;
                rub rubVar = tubVar.a;
                if (rubVar != null) {
                    rubVar.g();
                    tubVar.a = null;
                }
                rub rubVar2 = new rub(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        tub tubVar2 = tubVar;
                        switch (b) {
                            case 0:
                                tubVar2.invalidate();
                                return;
                            default:
                                Boolean bool = tub.f;
                                Runnable runnable = tubVar2.d;
                                if (runnable != null) {
                                    tubVar2.e = true;
                                    tubVar2.d = null;
                                    tub.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        tub tubVar2 = tubVar;
                        switch (b) {
                            case 0:
                                tubVar2.invalidate();
                                return;
                            default:
                                Boolean bool = tub.f;
                                Runnable runnable = tubVar2.d;
                                if (runnable != null) {
                                    tubVar2.e = true;
                                    tubVar2.d = null;
                                    tub.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                tubVar.a = rubVar2;
                rubVar2.a = g54.l(tubVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        sub subVar = (sub) arrayList.get(i3);
                        Bitmap bitmap = subVar.e;
                        if (bitmap != null) {
                            tubVar.a.c(subVar.f, bitmap, subVar.c, subVar.d);
                        } else {
                            ArrayList arrayList2 = subVar.b;
                            rub rubVar3 = tubVar.a;
                            if (arrayList2 != null) {
                                rubVar3.d(arrayList2, subVar.d);
                            } else {
                                rubVar3.b(subVar.g, subVar.a, subVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(tubVar.b);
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
                cw5 cw5Var = (cw5) this.b;
                bw5 bw5Var = cw5Var.J;
                if (bw5Var != null) {
                    bw5Var.postRunnable(new xc5(bw5Var, (byte) 21));
                    cw5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                ju9 ju9Var = ((fu9) this.b).j;
                ju9Var.b("preview surface destroyed: active=" + ((fu9) this.b).U);
                if (((fu9) this.b).U) {
                    ((fu9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                qwa qwaVar = ((rwa) this.b).f;
                if (qwaVar != null) {
                    qwaVar.a = false;
                    ((rwa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((mub) this.b).c.f(null, true);
                return false;
            case 5:
                tub tubVar = (tub) this.b;
                rub rubVar = tubVar.a;
                if (rubVar != null) {
                    rubVar.g();
                    tubVar.a = null;
                }
                Runnable runnable = tubVar.d;
                if (runnable != null) {
                    tubVar.d = null;
                    tub.b(runnable);
                }
                return false;
            default:
                o6d o6dVar = (o6d) this.b;
                TextureView textureView = o6dVar.d;
                if (!o6dVar.T) {
                    return true;
                }
                if (o6dVar.a0) {
                    o6dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                o6dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((cw5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                xk8 xk8Var = (xk8) this.b;
                if (i > 0 && i2 > 0) {
                    xk8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                fu9 fu9Var = (fu9) this.b;
                ju9 ju9Var = fu9Var.j;
                ju9Var.b("preview surface size changed: view=" + i + "x" + i2);
                fu9Var.c0();
                return;
            case 3:
                qwa qwaVar = ((rwa) this.b).f;
                if (qwaVar != null) {
                    synchronized (qwaVar.e) {
                        qwaVar.f = true;
                        qwaVar.h = i;
                        qwaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                rub rubVar = ((tub) this.b).a;
                if (rubVar != null && (handler = rubVar.getHandler()) != null && rubVar.b.get()) {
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
                if (((fu9) this.b).X) {
                    ((fu9) this.b).X = false;
                    ju9 ju9Var = ((fu9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((fu9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(fu9.y(((fu9) this.b).H0));
                    ju9Var.b(sb.toString());
                    yv9 yv9Var = (yv9) ((fu9) this.b).k.b;
                    Handler handler = yv9Var.i;
                    yi4 yi4Var = yv9Var.d;
                    Objects.requireNonNull(yi4Var);
                    handler.post(new l79(yi4Var, (byte) 26));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                fu9 fu9Var = (fu9) this.b;
                if (fu9Var.I0 == 0) {
                    fu9Var.I0 = elapsedRealtimeNanos;
                    ju9 ju9Var2 = fu9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((fu9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((fu9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    yu5 yu5Var = ((fu9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(yu5Var.getWidth(), yu5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((fu9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((fu9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((fu9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((fu9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((fu9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((fu9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    ju9Var2.b(sb2.toString());
                }
                fu9 fu9Var2 = (fu9) this.b;
                long j4 = fu9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    fu9Var2.M0++;
                    fu9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    fu9Var2.O0 = (d * d) + fu9Var2.O0;
                    long j6 = fu9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        fu9Var2.P0 = j5;
                    }
                    fu9Var2.Q0 = Math.max(fu9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        fu9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        fu9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                fu9 fu9Var3 = (fu9) this.b;
                fu9Var3.K0 = elapsedRealtimeNanos;
                long j7 = fu9Var3.L0;
                if (timestamp > j7) {
                    if (fu9Var3.U0 == j) {
                        fu9Var3.U0 = timestamp;
                    }
                    fu9Var3.V0 = timestamp;
                    fu9Var3.T0 += j2;
                } else if (j7 != j) {
                    fu9Var3.W0 += j2;
                }
                fu9Var3.L0 = timestamp;
                fu9Var3.J0 += j2;
                if (elapsedRealtimeNanos - fu9Var3.I0 >= 5000000000L) {
                    yu5 yu5Var2 = fu9Var3.c;
                    long j8 = fu9Var3.V0 - fu9Var3.U0;
                    if (j8 > j) {
                        long j9 = fu9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            fu9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) fu9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + fu9.d(fu9Var3.N0, fu9Var3.M0) + ", min=" + (((float) fu9Var3.P0) / 1000000.0f) + ", max=" + (((float) fu9Var3.Q0) / 1000000.0f) + ", jitter=" + fu9.V(fu9Var3.O0, fu9Var3.N0, fu9Var3.M0) + "}, gaps={over50ms=" + fu9Var3.R0 + ", over100ms=" + fu9Var3.S0 + "}, nonMonotonicTimestamps=" + fu9Var3.W0 + ", viewState={shown=" + yu5Var2.isShown() + ", alpha=" + yu5Var2.getAlpha() + ", windowVisibility=" + yu5Var2.getWindowVisibility() + "}");
                            fu9Var3.P();
                            fu9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    fu9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) fu9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + fu9.d(fu9Var3.N0, fu9Var3.M0) + ", min=" + (((float) fu9Var3.P0) / 1000000.0f) + ", max=" + (((float) fu9Var3.Q0) / 1000000.0f) + ", jitter=" + fu9.V(fu9Var3.O0, fu9Var3.N0, fu9Var3.M0) + "}, gaps={over50ms=" + fu9Var3.R0 + ", over100ms=" + fu9Var3.S0 + "}, nonMonotonicTimestamps=" + fu9Var3.W0 + ", viewState={shown=" + yu5Var2.isShown() + ", alpha=" + yu5Var2.getAlpha() + ", windowVisibility=" + yu5Var2.getWindowVisibility() + "}");
                    fu9Var3.P();
                    fu9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                o6d o6dVar = (o6d) this.b;
                if (o6dVar.r == 1) {
                    o6dVar.n.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 13));
                    o6dVar.n.invalidate();
                    return;
                }
                return;
        }
    }

    private final void d(SurfaceTexture surfaceTexture) {
    }

    private final void e(SurfaceTexture surfaceTexture) {
    }

    private final void f(SurfaceTexture surfaceTexture) {
    }

    private final void g(SurfaceTexture surfaceTexture) {
    }

    private final void h(SurfaceTexture surfaceTexture) {
    }

    private final void a(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void b(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    private final void c(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
