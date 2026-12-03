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
public final class sv5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public sv5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                uv5 uv5Var = (uv5) this.b;
                if (uv5Var.J == null && surfaceTexture != null) {
                    uv5Var.J = new tv5(uv5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    uv5Var.J.postRunnable(new sc5(this, (byte) 18));
                    tv5 tv5Var = uv5Var.J;
                    tv5Var.postRunnable(tv5Var.x);
                    return;
                }
                return;
            case 1:
                pj8 pj8Var = (pj8) this.b;
                EglRenderer eglRenderer = pj8Var.a;
                if (!pj8Var.c && pj8Var.b != surfaceTexture) {
                    pj8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                at9 at9Var = (at9) this.b;
                et9 et9Var = at9Var.j;
                et9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = at9Var.n;
                if (at9Var.U && handler != null && at9Var.c.isAvailable()) {
                    handler.post(new ps9(at9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                eva evaVar = (eva) this.b;
                if (evaVar.f == null) {
                    dva dvaVar = new dva(evaVar, surfaceTexture, i, i2, new cva(evaVar, (byte) 1));
                    evaVar.f = dvaVar;
                    dvaVar.start();
                    return;
                }
                return;
            case 4:
                ((zsb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final ftb ftbVar = (ftb) this.b;
                ArrayList arrayList = ftbVar.c;
                dtb dtbVar = ftbVar.a;
                if (dtbVar != null) {
                    dtbVar.g();
                    ftbVar.a = null;
                }
                dtb dtbVar2 = new dtb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        ftb ftbVar2 = ftbVar;
                        switch (b) {
                            case 0:
                                ftbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = ftb.f;
                                Runnable runnable = ftbVar2.d;
                                if (runnable != null) {
                                    ftbVar2.e = true;
                                    ftbVar2.d = null;
                                    ftb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        ftb ftbVar2 = ftbVar;
                        switch (b) {
                            case 0:
                                ftbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = ftb.f;
                                Runnable runnable = ftbVar2.d;
                                if (runnable != null) {
                                    ftbVar2.e = true;
                                    ftbVar2.d = null;
                                    ftb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                ftbVar.a = dtbVar2;
                dtbVar2.a = g54.l(ftbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        etb etbVar = (etb) arrayList.get(i3);
                        Bitmap bitmap = etbVar.e;
                        if (bitmap != null) {
                            ftbVar.a.c(etbVar.f, bitmap, etbVar.c, etbVar.d);
                        } else {
                            ArrayList arrayList2 = etbVar.b;
                            dtb dtbVar3 = ftbVar.a;
                            if (arrayList2 != null) {
                                dtbVar3.d(arrayList2, etbVar.d);
                            } else {
                                dtbVar3.b(etbVar.g, etbVar.a, etbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(ftbVar.b);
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
                uv5 uv5Var = (uv5) this.b;
                tv5 tv5Var = uv5Var.J;
                if (tv5Var != null) {
                    tv5Var.postRunnable(new sc5(tv5Var, (byte) 20));
                    uv5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                et9 et9Var = ((at9) this.b).j;
                et9Var.b("preview surface destroyed: active=" + ((at9) this.b).U);
                if (((at9) this.b).U) {
                    ((at9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                dva dvaVar = ((eva) this.b).f;
                if (dvaVar != null) {
                    dvaVar.a = false;
                    ((eva) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((zsb) this.b).c.f(null, true);
                return false;
            case 5:
                ftb ftbVar = (ftb) this.b;
                dtb dtbVar = ftbVar.a;
                if (dtbVar != null) {
                    dtbVar.g();
                    ftbVar.a = null;
                }
                Runnable runnable = ftbVar.d;
                if (runnable != null) {
                    ftbVar.d = null;
                    ftb.b(runnable);
                }
                return false;
            default:
                z4d z4dVar = (z4d) this.b;
                TextureView textureView = z4dVar.d;
                if (!z4dVar.T) {
                    return true;
                }
                if (z4dVar.a0) {
                    z4dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                z4dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((uv5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                pj8 pj8Var = (pj8) this.b;
                if (i > 0 && i2 > 0) {
                    pj8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                at9 at9Var = (at9) this.b;
                et9 et9Var = at9Var.j;
                et9Var.b("preview surface size changed: view=" + i + "x" + i2);
                at9Var.a0();
                return;
            case 3:
                dva dvaVar = ((eva) this.b).f;
                if (dvaVar != null) {
                    synchronized (dvaVar.e) {
                        dvaVar.f = true;
                        dvaVar.h = i;
                        dvaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                dtb dtbVar = ((ftb) this.b).a;
                if (dtbVar != null && (handler = dtbVar.getHandler()) != null && dtbVar.b.get()) {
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
                if (((at9) this.b).X) {
                    ((at9) this.b).X = false;
                    et9 et9Var = ((at9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((at9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(at9.x(((at9) this.b).F0));
                    et9Var.b(sb.toString());
                    tu9 tu9Var = (tu9) ((at9) this.b).k.b;
                    Handler handler = tu9Var.i;
                    do4 do4Var = tu9Var.d;
                    Objects.requireNonNull(do4Var);
                    handler.post(new n99(do4Var, (byte) 22));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                at9 at9Var = (at9) this.b;
                if (at9Var.G0 == 0) {
                    at9Var.G0 = elapsedRealtimeNanos;
                    et9 et9Var2 = at9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((at9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((at9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    qu5 qu5Var = ((at9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(qu5Var.getWidth(), qu5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((at9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((at9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((at9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((at9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((at9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((at9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    et9Var2.b(sb2.toString());
                }
                at9 at9Var2 = (at9) this.b;
                long j4 = at9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    at9Var2.K0++;
                    at9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    at9Var2.M0 = (d * d) + at9Var2.M0;
                    long j6 = at9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        at9Var2.N0 = j5;
                    }
                    at9Var2.O0 = Math.max(at9Var2.O0, j5);
                    if (j5 > 50000000) {
                        at9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        at9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                at9 at9Var3 = (at9) this.b;
                at9Var3.I0 = elapsedRealtimeNanos;
                long j7 = at9Var3.J0;
                if (timestamp > j7) {
                    if (at9Var3.S0 == j) {
                        at9Var3.S0 = timestamp;
                    }
                    at9Var3.T0 = timestamp;
                    at9Var3.R0 += j2;
                } else if (j7 != j) {
                    at9Var3.U0 += j2;
                }
                at9Var3.J0 = timestamp;
                at9Var3.H0 += j2;
                if (elapsedRealtimeNanos - at9Var3.G0 >= 5000000000L) {
                    qu5 qu5Var2 = at9Var3.c;
                    long j8 = at9Var3.T0 - at9Var3.S0;
                    if (j8 > j) {
                        long j9 = at9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            at9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) at9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + at9.d(at9Var3.L0, at9Var3.K0) + ", min=" + (((float) at9Var3.N0) / 1000000.0f) + ", max=" + (((float) at9Var3.O0) / 1000000.0f) + ", jitter=" + at9.U(at9Var3.M0, at9Var3.L0, at9Var3.K0) + "}, gaps={over50ms=" + at9Var3.P0 + ", over100ms=" + at9Var3.Q0 + "}, nonMonotonicTimestamps=" + at9Var3.U0 + ", viewState={shown=" + qu5Var2.isShown() + ", alpha=" + qu5Var2.getAlpha() + ", windowVisibility=" + qu5Var2.getWindowVisibility() + "}");
                            at9Var3.O();
                            at9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    at9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) at9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + at9.d(at9Var3.L0, at9Var3.K0) + ", min=" + (((float) at9Var3.N0) / 1000000.0f) + ", max=" + (((float) at9Var3.O0) / 1000000.0f) + ", jitter=" + at9.U(at9Var3.M0, at9Var3.L0, at9Var3.K0) + "}, gaps={over50ms=" + at9Var3.P0 + ", over100ms=" + at9Var3.Q0 + "}, nonMonotonicTimestamps=" + at9Var3.U0 + ", viewState={shown=" + qu5Var2.isShown() + ", alpha=" + qu5Var2.getAlpha() + ", windowVisibility=" + qu5Var2.getWindowVisibility() + "}");
                    at9Var3.O();
                    at9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                z4d z4dVar = (z4d) this.b;
                if (z4dVar.r == 1) {
                    z4dVar.n.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 13));
                    z4dVar.n.invalidate();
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
