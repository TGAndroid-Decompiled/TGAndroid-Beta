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
public final class l46 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public l46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                o46 o46Var = (o46) this.b;
                if (o46Var.M == null && surfaceTexture != null) {
                    o46Var.M = new n46(o46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    o46Var.M.postRunnable(new lb5(this, (byte) 28));
                    n46 n46Var = o46Var.M;
                    n46Var.postRunnable(n46Var.x);
                    return;
                }
                return;
            case 1:
                fv8 fv8Var = (fv8) this.b;
                EglRenderer eglRenderer = fv8Var.a;
                if (!fv8Var.c && fv8Var.b != surfaceTexture) {
                    fv8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                w4a w4aVar = (w4a) this.b;
                z4a z4aVar = w4aVar.j;
                z4aVar.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = w4aVar.n;
                if (w4aVar.V && handler != null && w4aVar.c.isAvailable()) {
                    handler.post(new k4a(w4aVar, (byte) 1));
                    return;
                }
                return;
            case 3:
                q8b q8bVar = (q8b) this.b;
                if (q8bVar.f == null) {
                    p8b p8bVar = new p8b(q8bVar, surfaceTexture, i, i2, new o8b(q8bVar, (byte) 1));
                    q8bVar.f = p8bVar;
                    p8bVar.start();
                    return;
                }
                return;
            case 4:
                ((rqd) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final xqd xqdVar = (xqd) this.b;
                ArrayList arrayList = xqdVar.c;
                vqd vqdVar = xqdVar.a;
                if (vqdVar != null) {
                    vqdVar.g();
                    xqdVar.a = null;
                }
                vqd vqdVar2 = new vqd(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xqd xqdVar2 = xqdVar;
                        switch (b) {
                            case 0:
                                xqdVar2.invalidate();
                                return;
                            default:
                                Boolean bool = xqd.f;
                                Runnable runnable = xqdVar2.d;
                                if (runnable != null) {
                                    xqdVar2.e = true;
                                    xqdVar2.d = null;
                                    xqd.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        xqd xqdVar2 = xqdVar;
                        switch (b) {
                            case 0:
                                xqdVar2.invalidate();
                                return;
                            default:
                                Boolean bool = xqd.f;
                                Runnable runnable = xqdVar2.d;
                                if (runnable != null) {
                                    xqdVar2.e = true;
                                    xqdVar2.d = null;
                                    xqd.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                xqdVar.a = vqdVar2;
                vqdVar2.a = x94.l(xqdVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        wqd wqdVar = (wqd) arrayList.get(i3);
                        Bitmap bitmap = wqdVar.e;
                        if (bitmap != null) {
                            xqdVar.a.c(wqdVar.f, bitmap, wqdVar.c, wqdVar.d);
                        } else {
                            ArrayList arrayList2 = wqdVar.b;
                            vqd vqdVar3 = xqdVar.a;
                            if (arrayList2 != null) {
                                vqdVar3.d(arrayList2, wqdVar.d);
                            } else {
                                vqdVar3.b(wqdVar.g, wqdVar.a, wqdVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(xqdVar.b);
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
                o46 o46Var = (o46) this.b;
                n46 n46Var = o46Var.M;
                if (n46Var != null) {
                    n46Var.postRunnable(new m46(n46Var, (byte) 0));
                    o46Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                z4a z4aVar = ((w4a) this.b).j;
                z4aVar.b("preview surface destroyed: active=" + ((w4a) this.b).V + ", stopping=" + ((w4a) this.b).Z);
                if (((w4a) this.b).V && !((w4a) this.b).Z) {
                    ((w4a) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                p8b p8bVar = ((q8b) this.b).f;
                if (p8bVar != null) {
                    p8bVar.a = false;
                    ((q8b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((rqd) this.b).c.f(null, true);
                return false;
            case 5:
                xqd xqdVar = (xqd) this.b;
                vqd vqdVar = xqdVar.a;
                if (vqdVar != null) {
                    vqdVar.g();
                    xqdVar.a = null;
                }
                Runnable runnable = xqdVar.d;
                if (runnable != null) {
                    xqdVar.d = null;
                    xqd.b(runnable);
                }
                return false;
            default:
                p5f p5fVar = (p5f) this.b;
                TextureView textureView = p5fVar.d;
                if (!p5fVar.W) {
                    return true;
                }
                if (p5fVar.d0) {
                    p5fVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                p5fVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((o46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                fv8 fv8Var = (fv8) this.b;
                if (i > 0 && i2 > 0) {
                    fv8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                w4a w4aVar = (w4a) this.b;
                z4a z4aVar = w4aVar.j;
                z4aVar.b("preview surface size changed: view=" + i + "x" + i2);
                w4aVar.f0();
                return;
            case 3:
                p8b p8bVar = ((q8b) this.b).f;
                if (p8bVar != null) {
                    synchronized (p8bVar.e) {
                        p8bVar.f = true;
                        p8bVar.h = i;
                        p8bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                vqd vqdVar = ((xqd) this.b).a;
                if (vqdVar != null && (handler = vqdVar.getHandler()) != null && vqdVar.b.get()) {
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
                m5a m5aVar = ((w4a) this.b).v;
                if (m5aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = m5aVar.I1;
                    if (j4 != 0 && timestamp >= j4) {
                        m5aVar.J1 = true;
                    }
                    if (m5aVar.D1) {
                        m5aVar.Q1++;
                        if (timestamp != m5aVar.S1) {
                            m5aVar.R1++;
                        }
                        m5aVar.S1 = timestamp;
                    }
                }
                if (((w4a) this.b).Y) {
                    ((w4a) this.b).Y = false;
                    z4a z4aVar = ((w4a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((w4a) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(w4a.y(((w4a) this.b).J0));
                    z4aVar.b(sb.toString());
                    y6a y6aVar = (y6a) ((w4a) this.b).k.b;
                    Handler handler = y6aVar.i;
                    hk3 hk3Var = y6aVar.d;
                    Objects.requireNonNull(hk3Var);
                    handler.post(new o6a(hk3Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                w4a w4aVar = (w4a) this.b;
                if (!w4aVar.C1 && w4aVar.e0) {
                    w4a w4aVar2 = (w4a) this.b;
                    w4aVar2.C1 = true;
                    y6a y6aVar2 = (y6a) w4aVar2.k.b;
                    Handler handler2 = y6aVar2.i;
                    hk3 hk3Var2 = y6aVar2.d;
                    Objects.requireNonNull(hk3Var2);
                    handler2.post(new o6a(hk3Var2, (byte) 1));
                }
                w4a w4aVar3 = (w4a) this.b;
                if (w4aVar3.K0 == 0) {
                    w4aVar3.K0 = elapsedRealtimeNanos;
                    z4a z4aVar2 = w4aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((w4a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((w4a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    g36 g36Var = ((w4a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(g36Var.getWidth(), g36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((w4a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((w4a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((w4a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((w4a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((w4a) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((w4a) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    z4aVar2.b(sb2.toString());
                }
                w4a w4aVar4 = (w4a) this.b;
                long j5 = w4aVar4.M0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    w4aVar4.O0++;
                    w4aVar4.P0 += j6;
                    j2 = 1;
                    double d = j6;
                    w4aVar4.Q0 = (d * d) + w4aVar4.Q0;
                    long j7 = w4aVar4.R0;
                    if (j7 == 0 || j6 < j7) {
                        w4aVar4.R0 = j6;
                    }
                    w4aVar4.S0 = Math.max(w4aVar4.S0, j6);
                    if (j6 > 50000000) {
                        w4aVar4.T0++;
                    }
                    if (j6 > 100000000) {
                        w4aVar4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                w4a w4aVar5 = (w4a) this.b;
                w4aVar5.M0 = elapsedRealtimeNanos;
                long j8 = w4aVar5.N0;
                if (timestamp2 > j8) {
                    if (w4aVar5.W0 == j) {
                        w4aVar5.W0 = timestamp2;
                    }
                    w4aVar5.X0 = timestamp2;
                    w4aVar5.V0 += j2;
                } else if (j8 != j) {
                    w4aVar5.Y0 += j2;
                }
                w4aVar5.N0 = timestamp2;
                w4aVar5.L0 += j2;
                if (elapsedRealtimeNanos - w4aVar5.K0 >= 5000000000L) {
                    g36 g36Var2 = w4aVar5.c;
                    long j9 = w4aVar5.X0 - w4aVar5.W0;
                    if (j9 > j) {
                        long j10 = w4aVar5.V0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            w4aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) w4aVar5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + w4a.d(w4aVar5.P0, w4aVar5.O0) + ", min=" + (((float) w4aVar5.R0) / 1000000.0f) + ", max=" + (((float) w4aVar5.S0) / 1000000.0f) + ", jitter=" + w4a.Y(w4aVar5.Q0, w4aVar5.P0, w4aVar5.O0) + "}, gaps={over50ms=" + w4aVar5.T0 + ", over100ms=" + w4aVar5.U0 + "}, nonMonotonicTimestamps=" + w4aVar5.Y0 + ", viewState={shown=" + g36Var2.isShown() + ", alpha=" + g36Var2.getAlpha() + ", windowVisibility=" + g36Var2.getWindowVisibility() + "}");
                            w4aVar5.T();
                            w4aVar5.K0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    w4aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) w4aVar5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + w4a.d(w4aVar5.P0, w4aVar5.O0) + ", min=" + (((float) w4aVar5.R0) / 1000000.0f) + ", max=" + (((float) w4aVar5.S0) / 1000000.0f) + ", jitter=" + w4a.Y(w4aVar5.Q0, w4aVar5.P0, w4aVar5.O0) + "}, gaps={over50ms=" + w4aVar5.T0 + ", over100ms=" + w4aVar5.U0 + "}, nonMonotonicTimestamps=" + w4aVar5.Y0 + ", viewState={shown=" + g36Var2.isShown() + ", alpha=" + g36Var2.getAlpha() + ", windowVisibility=" + g36Var2.getWindowVisibility() + "}");
                    w4aVar5.T();
                    w4aVar5.K0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                p5f p5fVar = (p5f) this.b;
                if (p5fVar.r == 1) {
                    p5fVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    p5fVar.n.invalidate();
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
