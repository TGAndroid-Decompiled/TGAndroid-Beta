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
public final class ey5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public ey5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                gy5 gy5Var = (gy5) this.b;
                if (gy5Var.J == null && surfaceTexture != null) {
                    gy5Var.J = new fy5(gy5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    gy5Var.J.postRunnable(new ub5(this, (byte) 22));
                    fy5 fy5Var = gy5Var.J;
                    fy5Var.postRunnable(fy5Var.x);
                    return;
                }
                return;
            case 1:
                bn8 bn8Var = (bn8) this.b;
                EglRenderer eglRenderer = bn8Var.a;
                if (!bn8Var.c && bn8Var.b != surfaceTexture) {
                    bn8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                jw9 jw9Var = (jw9) this.b;
                nw9 nw9Var = jw9Var.j;
                nw9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = jw9Var.n;
                if (jw9Var.U && handler != null && jw9Var.c.isAvailable()) {
                    handler.post(new zv9(jw9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                yya yyaVar = (yya) this.b;
                if (yyaVar.f == null) {
                    xya xyaVar = new xya(yyaVar, surfaceTexture, i, i2, new wya(yyaVar, (byte) 1));
                    yyaVar.f = xyaVar;
                    xyaVar.start();
                    return;
                }
                return;
            case 4:
                ((ywb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final exb exbVar = (exb) this.b;
                ArrayList arrayList = exbVar.c;
                cxb cxbVar = exbVar.a;
                if (cxbVar != null) {
                    cxbVar.g();
                    exbVar.a = null;
                }
                cxb cxbVar2 = new cxb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        exb exbVar2 = exbVar;
                        switch (b) {
                            case 0:
                                exbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = exb.f;
                                Runnable runnable = exbVar2.d;
                                if (runnable != null) {
                                    exbVar2.e = true;
                                    exbVar2.d = null;
                                    exb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        exb exbVar2 = exbVar;
                        switch (b) {
                            case 0:
                                exbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = exb.f;
                                Runnable runnable = exbVar2.d;
                                if (runnable != null) {
                                    exbVar2.e = true;
                                    exbVar2.d = null;
                                    exb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                exbVar.a = cxbVar2;
                cxbVar2.a = a64.l(exbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        dxb dxbVar = (dxb) arrayList.get(i3);
                        Bitmap bitmap = dxbVar.e;
                        if (bitmap != null) {
                            exbVar.a.c(dxbVar.f, bitmap, dxbVar.c, dxbVar.d);
                        } else {
                            ArrayList arrayList2 = dxbVar.b;
                            cxb cxbVar3 = exbVar.a;
                            if (arrayList2 != null) {
                                cxbVar3.d(arrayList2, dxbVar.d);
                            } else {
                                cxbVar3.b(dxbVar.g, dxbVar.a, dxbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(exbVar.b);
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
                gy5 gy5Var = (gy5) this.b;
                fy5 fy5Var = gy5Var.J;
                if (fy5Var != null) {
                    fy5Var.postRunnable(new ub5(fy5Var, (byte) 24));
                    gy5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                nw9 nw9Var = ((jw9) this.b).j;
                nw9Var.b("preview surface destroyed: active=" + ((jw9) this.b).U);
                if (((jw9) this.b).U) {
                    ((jw9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                xya xyaVar = ((yya) this.b).f;
                if (xyaVar != null) {
                    xyaVar.a = false;
                    ((yya) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((ywb) this.b).c.f(null, true);
                return false;
            case 5:
                exb exbVar = (exb) this.b;
                cxb cxbVar = exbVar.a;
                if (cxbVar != null) {
                    cxbVar.g();
                    exbVar.a = null;
                }
                Runnable runnable = exbVar.d;
                if (runnable != null) {
                    exbVar.d = null;
                    exb.b(runnable);
                }
                return false;
            default:
                b9d b9dVar = (b9d) this.b;
                TextureView textureView = b9dVar.d;
                if (!b9dVar.T) {
                    return true;
                }
                if (b9dVar.a0) {
                    b9dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                b9dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((gy5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                bn8 bn8Var = (bn8) this.b;
                if (i > 0 && i2 > 0) {
                    bn8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                jw9 jw9Var = (jw9) this.b;
                nw9 nw9Var = jw9Var.j;
                nw9Var.b("preview surface size changed: view=" + i + "x" + i2);
                jw9Var.c0();
                return;
            case 3:
                xya xyaVar = ((yya) this.b).f;
                if (xyaVar != null) {
                    synchronized (xyaVar.e) {
                        xyaVar.f = true;
                        xyaVar.h = i;
                        xyaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                cxb cxbVar = ((exb) this.b).a;
                if (cxbVar != null && (handler = cxbVar.getHandler()) != null && cxbVar.b.get()) {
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
                if (((jw9) this.b).X) {
                    ((jw9) this.b).X = false;
                    nw9 nw9Var = ((jw9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((jw9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(jw9.y(((jw9) this.b).H0));
                    nw9Var.b(sb.toString());
                    cy9 cy9Var = (cy9) ((jw9) this.b).k.b;
                    Handler handler = cy9Var.i;
                    ul4 ul4Var = cy9Var.d;
                    Objects.requireNonNull(ul4Var);
                    handler.post(new fv9(ul4Var, (byte) 3));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                jw9 jw9Var = (jw9) this.b;
                if (jw9Var.I0 == 0) {
                    jw9Var.I0 = elapsedRealtimeNanos;
                    nw9 nw9Var2 = jw9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((jw9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((jw9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    bx5 bx5Var = ((jw9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(bx5Var.getWidth(), bx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((jw9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((jw9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((jw9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((jw9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((jw9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((jw9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    nw9Var2.b(sb2.toString());
                }
                jw9 jw9Var2 = (jw9) this.b;
                long j4 = jw9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    jw9Var2.M0++;
                    jw9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    jw9Var2.O0 = (d * d) + jw9Var2.O0;
                    long j6 = jw9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        jw9Var2.P0 = j5;
                    }
                    jw9Var2.Q0 = Math.max(jw9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        jw9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        jw9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                jw9 jw9Var3 = (jw9) this.b;
                jw9Var3.K0 = elapsedRealtimeNanos;
                long j7 = jw9Var3.L0;
                if (timestamp > j7) {
                    if (jw9Var3.U0 == j) {
                        jw9Var3.U0 = timestamp;
                    }
                    jw9Var3.V0 = timestamp;
                    jw9Var3.T0 += j2;
                } else if (j7 != j) {
                    jw9Var3.W0 += j2;
                }
                jw9Var3.L0 = timestamp;
                jw9Var3.J0 += j2;
                if (elapsedRealtimeNanos - jw9Var3.I0 >= 5000000000L) {
                    bx5 bx5Var2 = jw9Var3.c;
                    long j8 = jw9Var3.V0 - jw9Var3.U0;
                    if (j8 > j) {
                        long j9 = jw9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            jw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) jw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + jw9.d(jw9Var3.N0, jw9Var3.M0) + ", min=" + (((float) jw9Var3.P0) / 1000000.0f) + ", max=" + (((float) jw9Var3.Q0) / 1000000.0f) + ", jitter=" + jw9.V(jw9Var3.O0, jw9Var3.N0, jw9Var3.M0) + "}, gaps={over50ms=" + jw9Var3.R0 + ", over100ms=" + jw9Var3.S0 + "}, nonMonotonicTimestamps=" + jw9Var3.W0 + ", viewState={shown=" + bx5Var2.isShown() + ", alpha=" + bx5Var2.getAlpha() + ", windowVisibility=" + bx5Var2.getWindowVisibility() + "}");
                            jw9Var3.P();
                            jw9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    jw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) jw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + jw9.d(jw9Var3.N0, jw9Var3.M0) + ", min=" + (((float) jw9Var3.P0) / 1000000.0f) + ", max=" + (((float) jw9Var3.Q0) / 1000000.0f) + ", jitter=" + jw9.V(jw9Var3.O0, jw9Var3.N0, jw9Var3.M0) + "}, gaps={over50ms=" + jw9Var3.R0 + ", over100ms=" + jw9Var3.S0 + "}, nonMonotonicTimestamps=" + jw9Var3.W0 + ", viewState={shown=" + bx5Var2.isShown() + ", alpha=" + bx5Var2.getAlpha() + ", windowVisibility=" + bx5Var2.getWindowVisibility() + "}");
                    jw9Var3.P();
                    jw9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                b9d b9dVar = (b9d) this.b;
                if (b9dVar.r == 1) {
                    b9dVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    b9dVar.n.invalidate();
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
