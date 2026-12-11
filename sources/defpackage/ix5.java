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
public final class ix5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public ix5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                kx5 kx5Var = (kx5) this.b;
                if (kx5Var.J == null && surfaceTexture != null) {
                    kx5Var.J = new jx5(kx5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    kx5Var.J.postRunnable(new cb5(this, (byte) 21));
                    jx5 jx5Var = kx5Var.J;
                    jx5Var.postRunnable(jx5Var.x);
                    return;
                }
                return;
            case 1:
                bm8 bm8Var = (bm8) this.b;
                EglRenderer eglRenderer = bm8Var.a;
                if (!bm8Var.c && bm8Var.b != surfaceTexture) {
                    bm8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                cv9 cv9Var = (cv9) this.b;
                gv9 gv9Var = cv9Var.j;
                gv9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = cv9Var.n;
                if (cv9Var.U && handler != null && cv9Var.c.isAvailable()) {
                    handler.post(new su9(cv9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                pxa pxaVar = (pxa) this.b;
                if (pxaVar.f == null) {
                    oxa oxaVar = new oxa(pxaVar, surfaceTexture, i, i2, new nxa(pxaVar, (byte) 1));
                    pxaVar.f = oxaVar;
                    oxaVar.start();
                    return;
                }
                return;
            case 4:
                ((lvb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final rvb rvbVar = (rvb) this.b;
                ArrayList arrayList = rvbVar.c;
                pvb pvbVar = rvbVar.a;
                if (pvbVar != null) {
                    pvbVar.g();
                    rvbVar.a = null;
                }
                pvb pvbVar2 = new pvb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        rvb rvbVar2 = rvbVar;
                        switch (b) {
                            case 0:
                                rvbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = rvb.f;
                                Runnable runnable = rvbVar2.d;
                                if (runnable != null) {
                                    rvbVar2.e = true;
                                    rvbVar2.d = null;
                                    rvb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        rvb rvbVar2 = rvbVar;
                        switch (b) {
                            case 0:
                                rvbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = rvb.f;
                                Runnable runnable = rvbVar2.d;
                                if (runnable != null) {
                                    rvbVar2.e = true;
                                    rvbVar2.d = null;
                                    rvb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                rvbVar.a = pvbVar2;
                pvbVar2.a = m54.l(rvbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        qvb qvbVar = (qvb) arrayList.get(i3);
                        Bitmap bitmap = qvbVar.e;
                        if (bitmap != null) {
                            rvbVar.a.c(qvbVar.f, bitmap, qvbVar.c, qvbVar.d);
                        } else {
                            ArrayList arrayList2 = qvbVar.b;
                            pvb pvbVar3 = rvbVar.a;
                            if (arrayList2 != null) {
                                pvbVar3.d(arrayList2, qvbVar.d);
                            } else {
                                pvbVar3.b(qvbVar.g, qvbVar.a, qvbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(rvbVar.b);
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
                kx5 kx5Var = (kx5) this.b;
                jx5 jx5Var = kx5Var.J;
                if (jx5Var != null) {
                    jx5Var.postRunnable(new cb5(jx5Var, (byte) 23));
                    kx5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                gv9 gv9Var = ((cv9) this.b).j;
                gv9Var.b("preview surface destroyed: active=" + ((cv9) this.b).U);
                if (((cv9) this.b).U) {
                    ((cv9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                oxa oxaVar = ((pxa) this.b).f;
                if (oxaVar != null) {
                    oxaVar.a = false;
                    ((pxa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((lvb) this.b).c.f(null, true);
                return false;
            case 5:
                rvb rvbVar = (rvb) this.b;
                pvb pvbVar = rvbVar.a;
                if (pvbVar != null) {
                    pvbVar.g();
                    rvbVar.a = null;
                }
                Runnable runnable = rvbVar.d;
                if (runnable != null) {
                    rvbVar.d = null;
                    rvb.b(runnable);
                }
                return false;
            default:
                g7d g7dVar = (g7d) this.b;
                TextureView textureView = g7dVar.d;
                if (!g7dVar.T) {
                    return true;
                }
                if (g7dVar.a0) {
                    g7dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                g7dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((kx5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                bm8 bm8Var = (bm8) this.b;
                if (i > 0 && i2 > 0) {
                    bm8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                cv9 cv9Var = (cv9) this.b;
                gv9 gv9Var = cv9Var.j;
                gv9Var.b("preview surface size changed: view=" + i + "x" + i2);
                cv9Var.c0();
                return;
            case 3:
                oxa oxaVar = ((pxa) this.b).f;
                if (oxaVar != null) {
                    synchronized (oxaVar.e) {
                        oxaVar.f = true;
                        oxaVar.h = i;
                        oxaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                pvb pvbVar = ((rvb) this.b).a;
                if (pvbVar != null && (handler = pvbVar.getHandler()) != null && pvbVar.b.get()) {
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
                if (((cv9) this.b).X) {
                    ((cv9) this.b).X = false;
                    gv9 gv9Var = ((cv9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((cv9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(cv9.y(((cv9) this.b).H0));
                    gv9Var.b(sb.toString());
                    ww9 ww9Var = (ww9) ((cv9) this.b).k.b;
                    Handler handler = ww9Var.i;
                    dd3 dd3Var = ww9Var.d;
                    Objects.requireNonNull(dd3Var);
                    handler.post(new mw9(dd3Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                cv9 cv9Var = (cv9) this.b;
                if (cv9Var.I0 == 0) {
                    cv9Var.I0 = elapsedRealtimeNanos;
                    gv9 gv9Var2 = cv9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((cv9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((cv9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    fw5 fw5Var = ((cv9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(fw5Var.getWidth(), fw5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((cv9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((cv9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((cv9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((cv9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((cv9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((cv9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    gv9Var2.b(sb2.toString());
                }
                cv9 cv9Var2 = (cv9) this.b;
                long j4 = cv9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    cv9Var2.M0++;
                    cv9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    cv9Var2.O0 = (d * d) + cv9Var2.O0;
                    long j6 = cv9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        cv9Var2.P0 = j5;
                    }
                    cv9Var2.Q0 = Math.max(cv9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        cv9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        cv9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                cv9 cv9Var3 = (cv9) this.b;
                cv9Var3.K0 = elapsedRealtimeNanos;
                long j7 = cv9Var3.L0;
                if (timestamp > j7) {
                    if (cv9Var3.U0 == j) {
                        cv9Var3.U0 = timestamp;
                    }
                    cv9Var3.V0 = timestamp;
                    cv9Var3.T0 += j2;
                } else if (j7 != j) {
                    cv9Var3.W0 += j2;
                }
                cv9Var3.L0 = timestamp;
                cv9Var3.J0 += j2;
                if (elapsedRealtimeNanos - cv9Var3.I0 >= 5000000000L) {
                    fw5 fw5Var2 = cv9Var3.c;
                    long j8 = cv9Var3.V0 - cv9Var3.U0;
                    if (j8 > j) {
                        long j9 = cv9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            cv9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) cv9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + cv9.d(cv9Var3.N0, cv9Var3.M0) + ", min=" + (((float) cv9Var3.P0) / 1000000.0f) + ", max=" + (((float) cv9Var3.Q0) / 1000000.0f) + ", jitter=" + cv9.V(cv9Var3.O0, cv9Var3.N0, cv9Var3.M0) + "}, gaps={over50ms=" + cv9Var3.R0 + ", over100ms=" + cv9Var3.S0 + "}, nonMonotonicTimestamps=" + cv9Var3.W0 + ", viewState={shown=" + fw5Var2.isShown() + ", alpha=" + fw5Var2.getAlpha() + ", windowVisibility=" + fw5Var2.getWindowVisibility() + "}");
                            cv9Var3.P();
                            cv9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    cv9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) cv9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + cv9.d(cv9Var3.N0, cv9Var3.M0) + ", min=" + (((float) cv9Var3.P0) / 1000000.0f) + ", max=" + (((float) cv9Var3.Q0) / 1000000.0f) + ", jitter=" + cv9.V(cv9Var3.O0, cv9Var3.N0, cv9Var3.M0) + "}, gaps={over50ms=" + cv9Var3.R0 + ", over100ms=" + cv9Var3.S0 + "}, nonMonotonicTimestamps=" + cv9Var3.W0 + ", viewState={shown=" + fw5Var2.isShown() + ", alpha=" + fw5Var2.getAlpha() + ", windowVisibility=" + fw5Var2.getWindowVisibility() + "}");
                    cv9Var3.P();
                    cv9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                g7d g7dVar = (g7d) this.b;
                if (g7dVar.r == 1) {
                    g7dVar.n.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 12));
                    g7dVar.n.invalidate();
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
