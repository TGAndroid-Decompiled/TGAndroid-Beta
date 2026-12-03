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
public final class qv5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public qv5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                sv5 sv5Var = (sv5) this.b;
                if (sv5Var.J == null && surfaceTexture != null) {
                    sv5Var.J = new rv5(sv5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    sv5Var.J.postRunnable(new qc5(this, (byte) 18));
                    rv5 rv5Var = sv5Var.J;
                    rv5Var.postRunnable(rv5Var.x);
                    return;
                }
                return;
            case 1:
                oj8 oj8Var = (oj8) this.b;
                EglRenderer eglRenderer = oj8Var.a;
                if (!oj8Var.c && oj8Var.b != surfaceTexture) {
                    oj8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                zs9 zs9Var = (zs9) this.b;
                dt9 dt9Var = zs9Var.j;
                dt9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = zs9Var.n;
                if (zs9Var.U && handler != null && zs9Var.c.isAvailable()) {
                    handler.post(new os9(zs9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                dva dvaVar = (dva) this.b;
                if (dvaVar.f == null) {
                    cva cvaVar = new cva(dvaVar, surfaceTexture, i, i2, new bva(dvaVar, (byte) 1));
                    dvaVar.f = cvaVar;
                    cvaVar.start();
                    return;
                }
                return;
            case 4:
                ((ysb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final etb etbVar = (etb) this.b;
                ArrayList arrayList = etbVar.c;
                ctb ctbVar = etbVar.a;
                if (ctbVar != null) {
                    ctbVar.g();
                    etbVar.a = null;
                }
                ctb ctbVar2 = new ctb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        etb etbVar2 = etbVar;
                        switch (b) {
                            case 0:
                                etbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = etb.f;
                                Runnable runnable = etbVar2.d;
                                if (runnable != null) {
                                    etbVar2.e = true;
                                    etbVar2.d = null;
                                    etb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        etb etbVar2 = etbVar;
                        switch (b) {
                            case 0:
                                etbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = etb.f;
                                Runnable runnable = etbVar2.d;
                                if (runnable != null) {
                                    etbVar2.e = true;
                                    etbVar2.d = null;
                                    etb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                etbVar.a = ctbVar2;
                ctbVar2.a = f54.l(etbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        dtb dtbVar = (dtb) arrayList.get(i3);
                        Bitmap bitmap = dtbVar.e;
                        if (bitmap != null) {
                            etbVar.a.c(dtbVar.f, bitmap, dtbVar.c, dtbVar.d);
                        } else {
                            ArrayList arrayList2 = dtbVar.b;
                            ctb ctbVar3 = etbVar.a;
                            if (arrayList2 != null) {
                                ctbVar3.d(arrayList2, dtbVar.d);
                            } else {
                                ctbVar3.b(dtbVar.g, dtbVar.a, dtbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(etbVar.b);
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
                sv5 sv5Var = (sv5) this.b;
                rv5 rv5Var = sv5Var.J;
                if (rv5Var != null) {
                    rv5Var.postRunnable(new qc5(rv5Var, (byte) 20));
                    sv5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                dt9 dt9Var = ((zs9) this.b).j;
                dt9Var.b("preview surface destroyed: active=" + ((zs9) this.b).U);
                if (((zs9) this.b).U) {
                    ((zs9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                cva cvaVar = ((dva) this.b).f;
                if (cvaVar != null) {
                    cvaVar.a = false;
                    ((dva) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((ysb) this.b).c.f(null, true);
                return false;
            case 5:
                etb etbVar = (etb) this.b;
                ctb ctbVar = etbVar.a;
                if (ctbVar != null) {
                    ctbVar.g();
                    etbVar.a = null;
                }
                Runnable runnable = etbVar.d;
                if (runnable != null) {
                    etbVar.d = null;
                    etb.b(runnable);
                }
                return false;
            default:
                y4d y4dVar = (y4d) this.b;
                TextureView textureView = y4dVar.d;
                if (!y4dVar.T) {
                    return true;
                }
                if (y4dVar.a0) {
                    y4dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                y4dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((sv5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                oj8 oj8Var = (oj8) this.b;
                if (i > 0 && i2 > 0) {
                    oj8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                zs9 zs9Var = (zs9) this.b;
                dt9 dt9Var = zs9Var.j;
                dt9Var.b("preview surface size changed: view=" + i + "x" + i2);
                zs9Var.a0();
                return;
            case 3:
                cva cvaVar = ((dva) this.b).f;
                if (cvaVar != null) {
                    synchronized (cvaVar.e) {
                        cvaVar.f = true;
                        cvaVar.h = i;
                        cvaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                ctb ctbVar = ((etb) this.b).a;
                if (ctbVar != null && (handler = ctbVar.getHandler()) != null && ctbVar.b.get()) {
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
                if (((zs9) this.b).X) {
                    ((zs9) this.b).X = false;
                    dt9 dt9Var = ((zs9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((zs9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(zs9.x(((zs9) this.b).F0));
                    dt9Var.b(sb.toString());
                    su9 su9Var = (su9) ((zs9) this.b).k.b;
                    Handler handler = su9Var.i;
                    bo4 bo4Var = su9Var.d;
                    Objects.requireNonNull(bo4Var);
                    handler.post(new ta9(bo4Var, (byte) 21));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                zs9 zs9Var = (zs9) this.b;
                if (zs9Var.G0 == 0) {
                    zs9Var.G0 = elapsedRealtimeNanos;
                    dt9 dt9Var2 = zs9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((zs9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((zs9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ou5 ou5Var = ((zs9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ou5Var.getWidth(), ou5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((zs9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((zs9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((zs9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((zs9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((zs9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((zs9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    dt9Var2.b(sb2.toString());
                }
                zs9 zs9Var2 = (zs9) this.b;
                long j4 = zs9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    zs9Var2.K0++;
                    zs9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    zs9Var2.M0 = (d * d) + zs9Var2.M0;
                    long j6 = zs9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        zs9Var2.N0 = j5;
                    }
                    zs9Var2.O0 = Math.max(zs9Var2.O0, j5);
                    if (j5 > 50000000) {
                        zs9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        zs9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                zs9 zs9Var3 = (zs9) this.b;
                zs9Var3.I0 = elapsedRealtimeNanos;
                long j7 = zs9Var3.J0;
                if (timestamp > j7) {
                    if (zs9Var3.S0 == j) {
                        zs9Var3.S0 = timestamp;
                    }
                    zs9Var3.T0 = timestamp;
                    zs9Var3.R0 += j2;
                } else if (j7 != j) {
                    zs9Var3.U0 += j2;
                }
                zs9Var3.J0 = timestamp;
                zs9Var3.H0 += j2;
                if (elapsedRealtimeNanos - zs9Var3.G0 >= 5000000000L) {
                    ou5 ou5Var2 = zs9Var3.c;
                    long j8 = zs9Var3.T0 - zs9Var3.S0;
                    if (j8 > j) {
                        long j9 = zs9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            zs9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) zs9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + zs9.d(zs9Var3.L0, zs9Var3.K0) + ", min=" + (((float) zs9Var3.N0) / 1000000.0f) + ", max=" + (((float) zs9Var3.O0) / 1000000.0f) + ", jitter=" + zs9.U(zs9Var3.M0, zs9Var3.L0, zs9Var3.K0) + "}, gaps={over50ms=" + zs9Var3.P0 + ", over100ms=" + zs9Var3.Q0 + "}, nonMonotonicTimestamps=" + zs9Var3.U0 + ", viewState={shown=" + ou5Var2.isShown() + ", alpha=" + ou5Var2.getAlpha() + ", windowVisibility=" + ou5Var2.getWindowVisibility() + "}");
                            zs9Var3.O();
                            zs9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    zs9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) zs9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + zs9.d(zs9Var3.L0, zs9Var3.K0) + ", min=" + (((float) zs9Var3.N0) / 1000000.0f) + ", max=" + (((float) zs9Var3.O0) / 1000000.0f) + ", jitter=" + zs9.U(zs9Var3.M0, zs9Var3.L0, zs9Var3.K0) + "}, gaps={over50ms=" + zs9Var3.P0 + ", over100ms=" + zs9Var3.Q0 + "}, nonMonotonicTimestamps=" + zs9Var3.U0 + ", viewState={shown=" + ou5Var2.isShown() + ", alpha=" + ou5Var2.getAlpha() + ", windowVisibility=" + ou5Var2.getWindowVisibility() + "}");
                    zs9Var3.O();
                    zs9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                y4d y4dVar = (y4d) this.b;
                if (y4dVar.r == 1) {
                    y4dVar.n.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 13));
                    y4dVar.n.invalidate();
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
