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
public final class hy5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public hy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                jy5 jy5Var = (jy5) this.b;
                if (jy5Var.J == null && surfaceTexture != null) {
                    jy5Var.J = new iy5(jy5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    jy5Var.J.postRunnable(new xb5(this, (byte) 22));
                    iy5 iy5Var = jy5Var.J;
                    iy5Var.postRunnable(iy5Var.x);
                    return;
                }
                return;
            case 1:
                fn8 fn8Var = (fn8) this.b;
                EglRenderer eglRenderer = fn8Var.a;
                if (!fn8Var.c && fn8Var.b != surfaceTexture) {
                    fn8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                nw9 nw9Var = (nw9) this.b;
                rw9 rw9Var = nw9Var.j;
                rw9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = nw9Var.n;
                if (nw9Var.U && handler != null && nw9Var.c.isAvailable()) {
                    handler.post(new dw9(nw9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                cza czaVar = (cza) this.b;
                if (czaVar.f == null) {
                    bza bzaVar = new bza(czaVar, surfaceTexture, i, i2, new aza(czaVar, (byte) 1));
                    czaVar.f = bzaVar;
                    bzaVar.start();
                    return;
                }
                return;
            case 4:
                ((hxb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final nxb nxbVar = (nxb) this.b;
                ArrayList arrayList = nxbVar.c;
                lxb lxbVar = nxbVar.a;
                if (lxbVar != null) {
                    lxbVar.g();
                    nxbVar.a = null;
                }
                lxb lxbVar2 = new lxb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        nxb nxbVar2 = nxbVar;
                        switch (b) {
                            case 0:
                                nxbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = nxb.f;
                                Runnable runnable = nxbVar2.d;
                                if (runnable != null) {
                                    nxbVar2.e = true;
                                    nxbVar2.d = null;
                                    nxb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        nxb nxbVar2 = nxbVar;
                        switch (b) {
                            case 0:
                                nxbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = nxb.f;
                                Runnable runnable = nxbVar2.d;
                                if (runnable != null) {
                                    nxbVar2.e = true;
                                    nxbVar2.d = null;
                                    nxb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                nxbVar.a = lxbVar2;
                lxbVar2.a = d64.k(nxbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        mxb mxbVar = (mxb) arrayList.get(i3);
                        Bitmap bitmap = mxbVar.e;
                        if (bitmap != null) {
                            nxbVar.a.c(mxbVar.f, bitmap, mxbVar.c, mxbVar.d);
                        } else {
                            ArrayList arrayList2 = mxbVar.b;
                            lxb lxbVar3 = nxbVar.a;
                            if (arrayList2 != null) {
                                lxbVar3.d(arrayList2, mxbVar.d);
                            } else {
                                lxbVar3.b(mxbVar.g, mxbVar.a, mxbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(nxbVar.b);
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
                jy5 jy5Var = (jy5) this.b;
                iy5 iy5Var = jy5Var.J;
                if (iy5Var != null) {
                    iy5Var.postRunnable(new xb5(iy5Var, (byte) 24));
                    jy5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                rw9 rw9Var = ((nw9) this.b).j;
                rw9Var.b("preview surface destroyed: active=" + ((nw9) this.b).U);
                if (((nw9) this.b).U) {
                    ((nw9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                bza bzaVar = ((cza) this.b).f;
                if (bzaVar != null) {
                    bzaVar.a = false;
                    ((cza) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((hxb) this.b).c.f(null, true);
                return false;
            case 5:
                nxb nxbVar = (nxb) this.b;
                lxb lxbVar = nxbVar.a;
                if (lxbVar != null) {
                    lxbVar.g();
                    nxbVar.a = null;
                }
                Runnable runnable = nxbVar.d;
                if (runnable != null) {
                    nxbVar.d = null;
                    nxb.b(runnable);
                }
                return false;
            default:
                m9d m9dVar = (m9d) this.b;
                TextureView textureView = m9dVar.d;
                if (!m9dVar.T) {
                    return true;
                }
                if (m9dVar.a0) {
                    m9dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                m9dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((jy5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                fn8 fn8Var = (fn8) this.b;
                if (i > 0 && i2 > 0) {
                    fn8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                nw9 nw9Var = (nw9) this.b;
                rw9 rw9Var = nw9Var.j;
                rw9Var.b("preview surface size changed: view=" + i + "x" + i2);
                nw9Var.c0();
                return;
            case 3:
                bza bzaVar = ((cza) this.b).f;
                if (bzaVar != null) {
                    synchronized (bzaVar.e) {
                        bzaVar.f = true;
                        bzaVar.h = i;
                        bzaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                lxb lxbVar = ((nxb) this.b).a;
                if (lxbVar != null && (handler = lxbVar.getHandler()) != null && lxbVar.b.get()) {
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
                if (((nw9) this.b).X) {
                    ((nw9) this.b).X = false;
                    rw9 rw9Var = ((nw9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((nw9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(nw9.y(((nw9) this.b).H0));
                    rw9Var.b(sb.toString());
                    gy9 gy9Var = (gy9) ((nw9) this.b).k.b;
                    Handler handler = gy9Var.i;
                    xl4 xl4Var = gy9Var.d;
                    Objects.requireNonNull(xl4Var);
                    handler.post(new jv9(xl4Var, (byte) 3));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                nw9 nw9Var = (nw9) this.b;
                if (nw9Var.I0 == 0) {
                    nw9Var.I0 = elapsedRealtimeNanos;
                    rw9 rw9Var2 = nw9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((nw9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((nw9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ex5 ex5Var = ((nw9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ex5Var.getWidth(), ex5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((nw9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((nw9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((nw9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((nw9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((nw9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((nw9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    rw9Var2.b(sb2.toString());
                }
                nw9 nw9Var2 = (nw9) this.b;
                long j4 = nw9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    nw9Var2.M0++;
                    nw9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    nw9Var2.O0 = (d * d) + nw9Var2.O0;
                    long j6 = nw9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        nw9Var2.P0 = j5;
                    }
                    nw9Var2.Q0 = Math.max(nw9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        nw9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        nw9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                nw9 nw9Var3 = (nw9) this.b;
                nw9Var3.K0 = elapsedRealtimeNanos;
                long j7 = nw9Var3.L0;
                if (timestamp > j7) {
                    if (nw9Var3.U0 == j) {
                        nw9Var3.U0 = timestamp;
                    }
                    nw9Var3.V0 = timestamp;
                    nw9Var3.T0 += j2;
                } else if (j7 != j) {
                    nw9Var3.W0 += j2;
                }
                nw9Var3.L0 = timestamp;
                nw9Var3.J0 += j2;
                if (elapsedRealtimeNanos - nw9Var3.I0 >= 5000000000L) {
                    ex5 ex5Var2 = nw9Var3.c;
                    long j8 = nw9Var3.V0 - nw9Var3.U0;
                    if (j8 > j) {
                        long j9 = nw9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            nw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) nw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + nw9.d(nw9Var3.N0, nw9Var3.M0) + ", min=" + (((float) nw9Var3.P0) / 1000000.0f) + ", max=" + (((float) nw9Var3.Q0) / 1000000.0f) + ", jitter=" + nw9.V(nw9Var3.O0, nw9Var3.N0, nw9Var3.M0) + "}, gaps={over50ms=" + nw9Var3.R0 + ", over100ms=" + nw9Var3.S0 + "}, nonMonotonicTimestamps=" + nw9Var3.W0 + ", viewState={shown=" + ex5Var2.isShown() + ", alpha=" + ex5Var2.getAlpha() + ", windowVisibility=" + ex5Var2.getWindowVisibility() + "}");
                            nw9Var3.P();
                            nw9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    nw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) nw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + nw9.d(nw9Var3.N0, nw9Var3.M0) + ", min=" + (((float) nw9Var3.P0) / 1000000.0f) + ", max=" + (((float) nw9Var3.Q0) / 1000000.0f) + ", jitter=" + nw9.V(nw9Var3.O0, nw9Var3.N0, nw9Var3.M0) + "}, gaps={over50ms=" + nw9Var3.R0 + ", over100ms=" + nw9Var3.S0 + "}, nonMonotonicTimestamps=" + nw9Var3.W0 + ", viewState={shown=" + ex5Var2.isShown() + ", alpha=" + ex5Var2.getAlpha() + ", windowVisibility=" + ex5Var2.getWindowVisibility() + "}");
                    nw9Var3.P();
                    nw9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                m9d m9dVar = (m9d) this.b;
                if (m9dVar.r == 1) {
                    m9dVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    m9dVar.n.invalidate();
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
