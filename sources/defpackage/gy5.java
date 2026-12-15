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
public final class gy5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public gy5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                iy5 iy5Var = (iy5) this.b;
                if (iy5Var.J == null && surfaceTexture != null) {
                    iy5Var.J = new hy5(iy5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    iy5Var.J.postRunnable(new wb5(this, (byte) 22));
                    hy5 hy5Var = iy5Var.J;
                    hy5Var.postRunnable(hy5Var.x);
                    return;
                }
                return;
            case 1:
                en8 en8Var = (en8) this.b;
                EglRenderer eglRenderer = en8Var.a;
                if (!en8Var.c && en8Var.b != surfaceTexture) {
                    en8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                mw9 mw9Var = (mw9) this.b;
                qw9 qw9Var = mw9Var.j;
                qw9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = mw9Var.n;
                if (mw9Var.U && handler != null && mw9Var.c.isAvailable()) {
                    handler.post(new cw9(mw9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                bza bzaVar = (bza) this.b;
                if (bzaVar.f == null) {
                    aza azaVar = new aza(bzaVar, surfaceTexture, i, i2, new zya(bzaVar, (byte) 1));
                    bzaVar.f = azaVar;
                    azaVar.start();
                    return;
                }
                return;
            case 4:
                ((fxb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final lxb lxbVar = (lxb) this.b;
                ArrayList arrayList = lxbVar.c;
                jxb jxbVar = lxbVar.a;
                if (jxbVar != null) {
                    jxbVar.g();
                    lxbVar.a = null;
                }
                jxb jxbVar2 = new jxb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        lxb lxbVar2 = lxbVar;
                        switch (b) {
                            case 0:
                                lxbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = lxb.f;
                                Runnable runnable = lxbVar2.d;
                                if (runnable != null) {
                                    lxbVar2.e = true;
                                    lxbVar2.d = null;
                                    lxb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        lxb lxbVar2 = lxbVar;
                        switch (b) {
                            case 0:
                                lxbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = lxb.f;
                                Runnable runnable = lxbVar2.d;
                                if (runnable != null) {
                                    lxbVar2.e = true;
                                    lxbVar2.d = null;
                                    lxb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                lxbVar.a = jxbVar2;
                jxbVar2.a = c64.k(lxbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        kxb kxbVar = (kxb) arrayList.get(i3);
                        Bitmap bitmap = kxbVar.e;
                        if (bitmap != null) {
                            lxbVar.a.c(kxbVar.f, bitmap, kxbVar.c, kxbVar.d);
                        } else {
                            ArrayList arrayList2 = kxbVar.b;
                            jxb jxbVar3 = lxbVar.a;
                            if (arrayList2 != null) {
                                jxbVar3.d(arrayList2, kxbVar.d);
                            } else {
                                jxbVar3.b(kxbVar.g, kxbVar.a, kxbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(lxbVar.b);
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
                iy5 iy5Var = (iy5) this.b;
                hy5 hy5Var = iy5Var.J;
                if (hy5Var != null) {
                    hy5Var.postRunnable(new wb5(hy5Var, (byte) 24));
                    iy5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                qw9 qw9Var = ((mw9) this.b).j;
                qw9Var.b("preview surface destroyed: active=" + ((mw9) this.b).U);
                if (((mw9) this.b).U) {
                    ((mw9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                aza azaVar = ((bza) this.b).f;
                if (azaVar != null) {
                    azaVar.a = false;
                    ((bza) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((fxb) this.b).c.f(null, true);
                return false;
            case 5:
                lxb lxbVar = (lxb) this.b;
                jxb jxbVar = lxbVar.a;
                if (jxbVar != null) {
                    jxbVar.g();
                    lxbVar.a = null;
                }
                Runnable runnable = lxbVar.d;
                if (runnable != null) {
                    lxbVar.d = null;
                    lxb.b(runnable);
                }
                return false;
            default:
                k9d k9dVar = (k9d) this.b;
                TextureView textureView = k9dVar.d;
                if (!k9dVar.T) {
                    return true;
                }
                if (k9dVar.a0) {
                    k9dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                k9dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((iy5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                en8 en8Var = (en8) this.b;
                if (i > 0 && i2 > 0) {
                    en8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                mw9 mw9Var = (mw9) this.b;
                qw9 qw9Var = mw9Var.j;
                qw9Var.b("preview surface size changed: view=" + i + "x" + i2);
                mw9Var.c0();
                return;
            case 3:
                aza azaVar = ((bza) this.b).f;
                if (azaVar != null) {
                    synchronized (azaVar.e) {
                        azaVar.f = true;
                        azaVar.h = i;
                        azaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                jxb jxbVar = ((lxb) this.b).a;
                if (jxbVar != null && (handler = jxbVar.getHandler()) != null && jxbVar.b.get()) {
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
                if (((mw9) this.b).X) {
                    ((mw9) this.b).X = false;
                    qw9 qw9Var = ((mw9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((mw9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(mw9.y(((mw9) this.b).H0));
                    qw9Var.b(sb.toString());
                    fy9 fy9Var = (fy9) ((mw9) this.b).k.b;
                    Handler handler = fy9Var.i;
                    wl4 wl4Var = fy9Var.d;
                    Objects.requireNonNull(wl4Var);
                    handler.post(new iv9(wl4Var, (byte) 3));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                mw9 mw9Var = (mw9) this.b;
                if (mw9Var.I0 == 0) {
                    mw9Var.I0 = elapsedRealtimeNanos;
                    qw9 qw9Var2 = mw9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((mw9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((mw9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    dx5 dx5Var = ((mw9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(dx5Var.getWidth(), dx5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((mw9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((mw9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((mw9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((mw9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((mw9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((mw9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    qw9Var2.b(sb2.toString());
                }
                mw9 mw9Var2 = (mw9) this.b;
                long j4 = mw9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    mw9Var2.M0++;
                    mw9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    mw9Var2.O0 = (d * d) + mw9Var2.O0;
                    long j6 = mw9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        mw9Var2.P0 = j5;
                    }
                    mw9Var2.Q0 = Math.max(mw9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        mw9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        mw9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                mw9 mw9Var3 = (mw9) this.b;
                mw9Var3.K0 = elapsedRealtimeNanos;
                long j7 = mw9Var3.L0;
                if (timestamp > j7) {
                    if (mw9Var3.U0 == j) {
                        mw9Var3.U0 = timestamp;
                    }
                    mw9Var3.V0 = timestamp;
                    mw9Var3.T0 += j2;
                } else if (j7 != j) {
                    mw9Var3.W0 += j2;
                }
                mw9Var3.L0 = timestamp;
                mw9Var3.J0 += j2;
                if (elapsedRealtimeNanos - mw9Var3.I0 >= 5000000000L) {
                    dx5 dx5Var2 = mw9Var3.c;
                    long j8 = mw9Var3.V0 - mw9Var3.U0;
                    if (j8 > j) {
                        long j9 = mw9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            mw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) mw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + mw9.d(mw9Var3.N0, mw9Var3.M0) + ", min=" + (((float) mw9Var3.P0) / 1000000.0f) + ", max=" + (((float) mw9Var3.Q0) / 1000000.0f) + ", jitter=" + mw9.V(mw9Var3.O0, mw9Var3.N0, mw9Var3.M0) + "}, gaps={over50ms=" + mw9Var3.R0 + ", over100ms=" + mw9Var3.S0 + "}, nonMonotonicTimestamps=" + mw9Var3.W0 + ", viewState={shown=" + dx5Var2.isShown() + ", alpha=" + dx5Var2.getAlpha() + ", windowVisibility=" + dx5Var2.getWindowVisibility() + "}");
                            mw9Var3.P();
                            mw9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    mw9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) mw9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + mw9.d(mw9Var3.N0, mw9Var3.M0) + ", min=" + (((float) mw9Var3.P0) / 1000000.0f) + ", max=" + (((float) mw9Var3.Q0) / 1000000.0f) + ", jitter=" + mw9.V(mw9Var3.O0, mw9Var3.N0, mw9Var3.M0) + "}, gaps={over50ms=" + mw9Var3.R0 + ", over100ms=" + mw9Var3.S0 + "}, nonMonotonicTimestamps=" + mw9Var3.W0 + ", viewState={shown=" + dx5Var2.isShown() + ", alpha=" + dx5Var2.getAlpha() + ", windowVisibility=" + dx5Var2.getWindowVisibility() + "}");
                    mw9Var3.P();
                    mw9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                k9d k9dVar = (k9d) this.b;
                if (k9dVar.r == 1) {
                    k9dVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    k9dVar.n.invalidate();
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
