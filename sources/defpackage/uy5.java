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
public final class uy5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public uy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                wy5 wy5Var = (wy5) this.b;
                if (wy5Var.J == null && surfaceTexture != null) {
                    wy5Var.J = new vy5(wy5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    wy5Var.J.postRunnable(new ya5(this, (byte) 22));
                    vy5 vy5Var = wy5Var.J;
                    vy5Var.postRunnable(vy5Var.x);
                    return;
                }
                return;
            case 1:
                xo8 xo8Var = (xo8) this.b;
                EglRenderer eglRenderer = xo8Var.a;
                if (!xo8Var.c && xo8Var.b != surfaceTexture) {
                    xo8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                ky9 ky9Var = (ky9) this.b;
                oy9 oy9Var = ky9Var.j;
                oy9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = ky9Var.n;
                if (ky9Var.U && handler != null && ky9Var.c.isAvailable()) {
                    handler.post(new zx9(ky9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                c1b c1bVar = (c1b) this.b;
                if (c1bVar.f == null) {
                    b1b b1bVar = new b1b(c1bVar, surfaceTexture, i, i2, new a1b(c1bVar, (byte) 1));
                    c1bVar.f = b1bVar;
                    b1bVar.start();
                    return;
                }
                return;
            case 4:
                ((qzb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final wzb wzbVar = (wzb) this.b;
                ArrayList arrayList = wzbVar.c;
                uzb uzbVar = wzbVar.a;
                if (uzbVar != null) {
                    uzbVar.g();
                    wzbVar.a = null;
                }
                uzb uzbVar2 = new uzb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        wzb wzbVar2 = wzbVar;
                        switch (b) {
                            case 0:
                                wzbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = wzb.f;
                                Runnable runnable = wzbVar2.d;
                                if (runnable != null) {
                                    wzbVar2.e = true;
                                    wzbVar2.d = null;
                                    wzb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        wzb wzbVar2 = wzbVar;
                        switch (b) {
                            case 0:
                                wzbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = wzb.f;
                                Runnable runnable = wzbVar2.d;
                                if (runnable != null) {
                                    wzbVar2.e = true;
                                    wzbVar2.d = null;
                                    wzb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                wzbVar.a = uzbVar2;
                uzbVar2.a = b64.k(wzbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        vzb vzbVar = (vzb) arrayList.get(i3);
                        Bitmap bitmap = vzbVar.e;
                        if (bitmap != null) {
                            wzbVar.a.c(vzbVar.f, bitmap, vzbVar.c, vzbVar.d);
                        } else {
                            ArrayList arrayList2 = vzbVar.b;
                            uzb uzbVar3 = wzbVar.a;
                            if (arrayList2 != null) {
                                uzbVar3.d(arrayList2, vzbVar.d);
                            } else {
                                uzbVar3.b(vzbVar.g, vzbVar.a, vzbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(wzbVar.b);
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
                wy5 wy5Var = (wy5) this.b;
                vy5 vy5Var = wy5Var.J;
                if (vy5Var != null) {
                    vy5Var.postRunnable(new ya5(vy5Var, (byte) 24));
                    wy5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                oy9 oy9Var = ((ky9) this.b).j;
                oy9Var.b("preview surface destroyed: active=" + ((ky9) this.b).U);
                if (((ky9) this.b).U) {
                    ((ky9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                b1b b1bVar = ((c1b) this.b).f;
                if (b1bVar != null) {
                    b1bVar.a = false;
                    ((c1b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((qzb) this.b).c.f(null, true);
                return false;
            case 5:
                wzb wzbVar = (wzb) this.b;
                uzb uzbVar = wzbVar.a;
                if (uzbVar != null) {
                    uzbVar.g();
                    wzbVar.a = null;
                }
                Runnable runnable = wzbVar.d;
                if (runnable != null) {
                    wzbVar.d = null;
                    wzb.b(runnable);
                }
                return false;
            default:
                tcd tcdVar = (tcd) this.b;
                TextureView textureView = tcdVar.d;
                if (!tcdVar.T) {
                    return true;
                }
                if (tcdVar.a0) {
                    tcdVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                tcdVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((wy5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                xo8 xo8Var = (xo8) this.b;
                if (i > 0 && i2 > 0) {
                    xo8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                ky9 ky9Var = (ky9) this.b;
                oy9 oy9Var = ky9Var.j;
                oy9Var.b("preview surface size changed: view=" + i + "x" + i2);
                ky9Var.c0();
                return;
            case 3:
                b1b b1bVar = ((c1b) this.b).f;
                if (b1bVar != null) {
                    synchronized (b1bVar.e) {
                        b1bVar.f = true;
                        b1bVar.h = i;
                        b1bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                uzb uzbVar = ((wzb) this.b).a;
                if (uzbVar != null && (handler = uzbVar.getHandler()) != null && uzbVar.b.get()) {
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
                if (((ky9) this.b).X) {
                    ((ky9) this.b).X = false;
                    oy9 oy9Var = ((ky9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((ky9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(ky9.y(((ky9) this.b).H0));
                    oy9Var.b(sb.toString());
                    c0a c0aVar = (c0a) ((ky9) this.b).k.b;
                    Handler handler = c0aVar.i;
                    pr4 pr4Var = c0aVar.d;
                    Objects.requireNonNull(pr4Var);
                    handler.post(new gx9(pr4Var, (byte) 3));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                ky9 ky9Var = (ky9) this.b;
                if (ky9Var.I0 == 0) {
                    ky9Var.I0 = elapsedRealtimeNanos;
                    oy9 oy9Var2 = ky9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((ky9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((ky9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    rx5 rx5Var = ((ky9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(rx5Var.getWidth(), rx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((ky9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((ky9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((ky9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((ky9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((ky9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((ky9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    oy9Var2.b(sb2.toString());
                }
                ky9 ky9Var2 = (ky9) this.b;
                long j4 = ky9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    ky9Var2.M0++;
                    ky9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    ky9Var2.O0 = (d * d) + ky9Var2.O0;
                    long j6 = ky9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        ky9Var2.P0 = j5;
                    }
                    ky9Var2.Q0 = Math.max(ky9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        ky9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        ky9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                ky9 ky9Var3 = (ky9) this.b;
                ky9Var3.K0 = elapsedRealtimeNanos;
                long j7 = ky9Var3.L0;
                if (timestamp > j7) {
                    if (ky9Var3.U0 == j) {
                        ky9Var3.U0 = timestamp;
                    }
                    ky9Var3.V0 = timestamp;
                    ky9Var3.T0 += j2;
                } else if (j7 != j) {
                    ky9Var3.W0 += j2;
                }
                ky9Var3.L0 = timestamp;
                ky9Var3.J0 += j2;
                if (elapsedRealtimeNanos - ky9Var3.I0 >= 5000000000L) {
                    rx5 rx5Var2 = ky9Var3.c;
                    long j8 = ky9Var3.V0 - ky9Var3.U0;
                    if (j8 > j) {
                        long j9 = ky9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            ky9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) ky9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ky9.d(ky9Var3.N0, ky9Var3.M0) + ", min=" + (((float) ky9Var3.P0) / 1000000.0f) + ", max=" + (((float) ky9Var3.Q0) / 1000000.0f) + ", jitter=" + ky9.V(ky9Var3.O0, ky9Var3.N0, ky9Var3.M0) + "}, gaps={over50ms=" + ky9Var3.R0 + ", over100ms=" + ky9Var3.S0 + "}, nonMonotonicTimestamps=" + ky9Var3.W0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                            ky9Var3.P();
                            ky9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    ky9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) ky9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + ky9.d(ky9Var3.N0, ky9Var3.M0) + ", min=" + (((float) ky9Var3.P0) / 1000000.0f) + ", max=" + (((float) ky9Var3.Q0) / 1000000.0f) + ", jitter=" + ky9.V(ky9Var3.O0, ky9Var3.N0, ky9Var3.M0) + "}, gaps={over50ms=" + ky9Var3.R0 + ", over100ms=" + ky9Var3.S0 + "}, nonMonotonicTimestamps=" + ky9Var3.W0 + ", viewState={shown=" + rx5Var2.isShown() + ", alpha=" + rx5Var2.getAlpha() + ", windowVisibility=" + rx5Var2.getWindowVisibility() + "}");
                    ky9Var3.P();
                    ky9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                tcd tcdVar = (tcd) this.b;
                if (tcdVar.r == 1) {
                    tcdVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    tcdVar.n.invalidate();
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
