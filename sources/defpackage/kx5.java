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
public final class kx5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public kx5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                mx5 mx5Var = (mx5) this.b;
                if (mx5Var.J == null && surfaceTexture != null) {
                    mx5Var.J = new lx5(mx5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    mx5Var.J.postRunnable(new k75(this, (byte) 23));
                    lx5 lx5Var = mx5Var.J;
                    lx5Var.postRunnable(lx5Var.x);
                    return;
                }
                return;
            case 1:
                lm8 lm8Var = (lm8) this.b;
                EglRenderer eglRenderer = lm8Var.a;
                if (!lm8Var.c && lm8Var.b != surfaceTexture) {
                    lm8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                mv9 mv9Var = (mv9) this.b;
                qv9 qv9Var = mv9Var.j;
                qv9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = mv9Var.n;
                if (mv9Var.U && handler != null && mv9Var.c.isAvailable()) {
                    handler.post(new bv9(mv9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                vxa vxaVar = (vxa) this.b;
                if (vxaVar.f == null) {
                    uxa uxaVar = new uxa(vxaVar, surfaceTexture, i, i2, new txa(vxaVar, (byte) 1));
                    vxaVar.f = uxaVar;
                    uxaVar.start();
                    return;
                }
                return;
            case 4:
                ((pvb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final vvb vvbVar = (vvb) this.b;
                ArrayList arrayList = vvbVar.c;
                tvb tvbVar = vvbVar.a;
                if (tvbVar != null) {
                    tvbVar.g();
                    vvbVar.a = null;
                }
                tvb tvbVar2 = new tvb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        vvb vvbVar2 = vvbVar;
                        switch (b) {
                            case 0:
                                vvbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = vvb.f;
                                Runnable runnable = vvbVar2.d;
                                if (runnable != null) {
                                    vvbVar2.e = true;
                                    vvbVar2.d = null;
                                    vvb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        vvb vvbVar2 = vvbVar;
                        switch (b) {
                            case 0:
                                vvbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = vvb.f;
                                Runnable runnable = vvbVar2.d;
                                if (runnable != null) {
                                    vvbVar2.e = true;
                                    vvbVar2.d = null;
                                    vvb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                vvbVar.a = tvbVar2;
                tvbVar2.a = o54.l(vvbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        uvb uvbVar = (uvb) arrayList.get(i3);
                        Bitmap bitmap = uvbVar.e;
                        if (bitmap != null) {
                            vvbVar.a.c(uvbVar.f, bitmap, uvbVar.c, uvbVar.d);
                        } else {
                            ArrayList arrayList2 = uvbVar.b;
                            tvb tvbVar3 = vvbVar.a;
                            if (arrayList2 != null) {
                                tvbVar3.d(arrayList2, uvbVar.d);
                            } else {
                                tvbVar3.b(uvbVar.g, uvbVar.a, uvbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(vvbVar.b);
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
                mx5 mx5Var = (mx5) this.b;
                lx5 lx5Var = mx5Var.J;
                if (lx5Var != null) {
                    lx5Var.postRunnable(new k75(lx5Var, (byte) 25));
                    mx5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                qv9 qv9Var = ((mv9) this.b).j;
                qv9Var.b("preview surface destroyed: active=" + ((mv9) this.b).U);
                if (((mv9) this.b).U) {
                    ((mv9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                uxa uxaVar = ((vxa) this.b).f;
                if (uxaVar != null) {
                    uxaVar.a = false;
                    ((vxa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((pvb) this.b).c.f(null, true);
                return false;
            case 5:
                vvb vvbVar = (vvb) this.b;
                tvb tvbVar = vvbVar.a;
                if (tvbVar != null) {
                    tvbVar.g();
                    vvbVar.a = null;
                }
                Runnable runnable = vvbVar.d;
                if (runnable != null) {
                    vvbVar.d = null;
                    vvb.b(runnable);
                }
                return false;
            default:
                p7d p7dVar = (p7d) this.b;
                TextureView textureView = p7dVar.d;
                if (!p7dVar.T) {
                    return true;
                }
                if (p7dVar.a0) {
                    p7dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                p7dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((mx5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                lm8 lm8Var = (lm8) this.b;
                if (i > 0 && i2 > 0) {
                    lm8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                mv9 mv9Var = (mv9) this.b;
                qv9 qv9Var = mv9Var.j;
                qv9Var.b("preview surface size changed: view=" + i + "x" + i2);
                mv9Var.c0();
                return;
            case 3:
                uxa uxaVar = ((vxa) this.b).f;
                if (uxaVar != null) {
                    synchronized (uxaVar.e) {
                        uxaVar.f = true;
                        uxaVar.h = i;
                        uxaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                tvb tvbVar = ((vvb) this.b).a;
                if (tvbVar != null && (handler = tvbVar.getHandler()) != null && tvbVar.b.get()) {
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
                if (((mv9) this.b).X) {
                    ((mv9) this.b).X = false;
                    qv9 qv9Var = ((mv9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((mv9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(mv9.y(((mv9) this.b).H0));
                    qv9Var.b(sb.toString());
                    fx9 fx9Var = (fx9) ((mv9) this.b).k.b;
                    Handler handler = fx9Var.i;
                    wr3 wr3Var = fx9Var.d;
                    Objects.requireNonNull(wr3Var);
                    handler.post(new ku9(wr3Var, (byte) 2));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                mv9 mv9Var = (mv9) this.b;
                if (mv9Var.I0 == 0) {
                    mv9Var.I0 = elapsedRealtimeNanos;
                    qv9 qv9Var2 = mv9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((mv9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((mv9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    hw5 hw5Var = ((mv9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(hw5Var.getWidth(), hw5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((mv9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((mv9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((mv9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((mv9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((mv9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((mv9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    qv9Var2.b(sb2.toString());
                }
                mv9 mv9Var2 = (mv9) this.b;
                long j4 = mv9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    mv9Var2.M0++;
                    mv9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    mv9Var2.O0 = (d * d) + mv9Var2.O0;
                    long j6 = mv9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        mv9Var2.P0 = j5;
                    }
                    mv9Var2.Q0 = Math.max(mv9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        mv9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        mv9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                mv9 mv9Var3 = (mv9) this.b;
                mv9Var3.K0 = elapsedRealtimeNanos;
                long j7 = mv9Var3.L0;
                if (timestamp > j7) {
                    if (mv9Var3.U0 == j) {
                        mv9Var3.U0 = timestamp;
                    }
                    mv9Var3.V0 = timestamp;
                    mv9Var3.T0 += j2;
                } else if (j7 != j) {
                    mv9Var3.W0 += j2;
                }
                mv9Var3.L0 = timestamp;
                mv9Var3.J0 += j2;
                if (elapsedRealtimeNanos - mv9Var3.I0 >= 5000000000L) {
                    hw5 hw5Var2 = mv9Var3.c;
                    long j8 = mv9Var3.V0 - mv9Var3.U0;
                    if (j8 > j) {
                        long j9 = mv9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            mv9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) mv9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + mv9.d(mv9Var3.N0, mv9Var3.M0) + ", min=" + (((float) mv9Var3.P0) / 1000000.0f) + ", max=" + (((float) mv9Var3.Q0) / 1000000.0f) + ", jitter=" + mv9.V(mv9Var3.O0, mv9Var3.N0, mv9Var3.M0) + "}, gaps={over50ms=" + mv9Var3.R0 + ", over100ms=" + mv9Var3.S0 + "}, nonMonotonicTimestamps=" + mv9Var3.W0 + ", viewState={shown=" + hw5Var2.isShown() + ", alpha=" + hw5Var2.getAlpha() + ", windowVisibility=" + hw5Var2.getWindowVisibility() + "}");
                            mv9Var3.P();
                            mv9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    mv9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) mv9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + mv9.d(mv9Var3.N0, mv9Var3.M0) + ", min=" + (((float) mv9Var3.P0) / 1000000.0f) + ", max=" + (((float) mv9Var3.Q0) / 1000000.0f) + ", jitter=" + mv9.V(mv9Var3.O0, mv9Var3.N0, mv9Var3.M0) + "}, gaps={over50ms=" + mv9Var3.R0 + ", over100ms=" + mv9Var3.S0 + "}, nonMonotonicTimestamps=" + mv9Var3.W0 + ", viewState={shown=" + hw5Var2.isShown() + ", alpha=" + hw5Var2.getAlpha() + ", windowVisibility=" + hw5Var2.getWindowVisibility() + "}");
                    mv9Var3.P();
                    mv9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                p7d p7dVar = (p7d) this.b;
                if (p7dVar.r == 1) {
                    p7dVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 13));
                    p7dVar.n.invalidate();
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
