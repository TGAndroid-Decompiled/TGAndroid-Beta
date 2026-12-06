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
public final class fw5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public fw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                hw5 hw5Var = (hw5) this.b;
                if (hw5Var.J == null && surfaceTexture != null) {
                    hw5Var.J = new gw5(hw5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    hw5Var.J.postRunnable(new dd5(this, (byte) 19));
                    gw5 gw5Var = hw5Var.J;
                    gw5Var.postRunnable(gw5Var.x);
                    return;
                }
                return;
            case 1:
                el8 el8Var = (el8) this.b;
                EglRenderer eglRenderer = el8Var.a;
                if (!el8Var.c && el8Var.b != surfaceTexture) {
                    el8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                qu9 qu9Var = (qu9) this.b;
                uu9 uu9Var = qu9Var.j;
                uu9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = qu9Var.n;
                if (qu9Var.U && handler != null && qu9Var.c.isAvailable()) {
                    handler.post(new fu9(qu9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                zwa zwaVar = (zwa) this.b;
                if (zwaVar.f == null) {
                    ywa ywaVar = new ywa(zwaVar, surfaceTexture, i, i2, new xwa(zwaVar, (byte) 1));
                    zwaVar.f = ywaVar;
                    ywaVar.start();
                    return;
                }
                return;
            case 4:
                ((tub) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final avb avbVar = (avb) this.b;
                ArrayList arrayList = avbVar.c;
                yub yubVar = avbVar.a;
                if (yubVar != null) {
                    yubVar.g();
                    avbVar.a = null;
                }
                yub yubVar2 = new yub(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        avb avbVar2 = avbVar;
                        switch (b) {
                            case 0:
                                avbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = avb.f;
                                Runnable runnable = avbVar2.d;
                                if (runnable != null) {
                                    avbVar2.e = true;
                                    avbVar2.d = null;
                                    avb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        avb avbVar2 = avbVar;
                        switch (b) {
                            case 0:
                                avbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = avb.f;
                                Runnable runnable = avbVar2.d;
                                if (runnable != null) {
                                    avbVar2.e = true;
                                    avbVar2.d = null;
                                    avb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                avbVar.a = yubVar2;
                yubVar2.a = k54.l(avbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        zub zubVar = (zub) arrayList.get(i3);
                        Bitmap bitmap = zubVar.e;
                        if (bitmap != null) {
                            avbVar.a.c(zubVar.f, bitmap, zubVar.c, zubVar.d);
                        } else {
                            ArrayList arrayList2 = zubVar.b;
                            yub yubVar3 = avbVar.a;
                            if (arrayList2 != null) {
                                yubVar3.d(arrayList2, zubVar.d);
                            } else {
                                yubVar3.b(zubVar.g, zubVar.a, zubVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(avbVar.b);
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
                hw5 hw5Var = (hw5) this.b;
                gw5 gw5Var = hw5Var.J;
                if (gw5Var != null) {
                    gw5Var.postRunnable(new dd5(gw5Var, (byte) 21));
                    hw5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                uu9 uu9Var = ((qu9) this.b).j;
                uu9Var.b("preview surface destroyed: active=" + ((qu9) this.b).U);
                if (((qu9) this.b).U) {
                    ((qu9) this.b).N(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                ywa ywaVar = ((zwa) this.b).f;
                if (ywaVar != null) {
                    ywaVar.a = false;
                    ((zwa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((tub) this.b).c.f(null, true);
                return false;
            case 5:
                avb avbVar = (avb) this.b;
                yub yubVar = avbVar.a;
                if (yubVar != null) {
                    yubVar.g();
                    avbVar.a = null;
                }
                Runnable runnable = avbVar.d;
                if (runnable != null) {
                    avbVar.d = null;
                    avb.b(runnable);
                }
                return false;
            default:
                v6d v6dVar = (v6d) this.b;
                TextureView textureView = v6dVar.d;
                if (!v6dVar.T) {
                    return true;
                }
                if (v6dVar.a0) {
                    v6dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                v6dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((hw5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                el8 el8Var = (el8) this.b;
                if (i > 0 && i2 > 0) {
                    el8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                qu9 qu9Var = (qu9) this.b;
                uu9 uu9Var = qu9Var.j;
                uu9Var.b("preview surface size changed: view=" + i + "x" + i2);
                qu9Var.c0();
                return;
            case 3:
                ywa ywaVar = ((zwa) this.b).f;
                if (ywaVar != null) {
                    synchronized (ywaVar.e) {
                        ywaVar.f = true;
                        ywaVar.h = i;
                        ywaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                yub yubVar = ((avb) this.b).a;
                if (yubVar != null && (handler = yubVar.getHandler()) != null && yubVar.b.get()) {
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
                if (((qu9) this.b).X) {
                    ((qu9) this.b).X = false;
                    uu9 uu9Var = ((qu9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((qu9) this.b).m0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(qu9.y(((qu9) this.b).H0));
                    uu9Var.b(sb.toString());
                    jw9 jw9Var = (jw9) ((qu9) this.b).k.b;
                    Handler handler = jw9Var.i;
                    kt4 kt4Var = jw9Var.d;
                    Objects.requireNonNull(kt4Var);
                    handler.post(new u79(kt4Var, (byte) 26));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                qu9 qu9Var = (qu9) this.b;
                if (qu9Var.I0 == 0) {
                    qu9Var.I0 = elapsedRealtimeNanos;
                    uu9 uu9Var2 = qu9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((qu9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((qu9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    dv5 dv5Var = ((qu9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(dv5Var.getWidth(), dv5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((qu9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((qu9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((qu9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((qu9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((qu9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((qu9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    uu9Var2.b(sb2.toString());
                }
                qu9 qu9Var2 = (qu9) this.b;
                long j4 = qu9Var2.K0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    qu9Var2.M0++;
                    qu9Var2.N0 += j5;
                    j2 = 1;
                    double d = j5;
                    qu9Var2.O0 = (d * d) + qu9Var2.O0;
                    long j6 = qu9Var2.P0;
                    if (j6 == 0 || j5 < j6) {
                        qu9Var2.P0 = j5;
                    }
                    qu9Var2.Q0 = Math.max(qu9Var2.Q0, j5);
                    if (j5 > 50000000) {
                        qu9Var2.R0++;
                    }
                    if (j5 > 100000000) {
                        qu9Var2.S0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                qu9 qu9Var3 = (qu9) this.b;
                qu9Var3.K0 = elapsedRealtimeNanos;
                long j7 = qu9Var3.L0;
                if (timestamp > j7) {
                    if (qu9Var3.U0 == j) {
                        qu9Var3.U0 = timestamp;
                    }
                    qu9Var3.V0 = timestamp;
                    qu9Var3.T0 += j2;
                } else if (j7 != j) {
                    qu9Var3.W0 += j2;
                }
                qu9Var3.L0 = timestamp;
                qu9Var3.J0 += j2;
                if (elapsedRealtimeNanos - qu9Var3.I0 >= 5000000000L) {
                    dv5 dv5Var2 = qu9Var3.c;
                    long j8 = qu9Var3.V0 - qu9Var3.U0;
                    if (j8 > j) {
                        long j9 = qu9Var3.T0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            qu9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) qu9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + qu9.d(qu9Var3.N0, qu9Var3.M0) + ", min=" + (((float) qu9Var3.P0) / 1000000.0f) + ", max=" + (((float) qu9Var3.Q0) / 1000000.0f) + ", jitter=" + qu9.V(qu9Var3.O0, qu9Var3.N0, qu9Var3.M0) + "}, gaps={over50ms=" + qu9Var3.R0 + ", over100ms=" + qu9Var3.S0 + "}, nonMonotonicTimestamps=" + qu9Var3.W0 + ", viewState={shown=" + dv5Var2.isShown() + ", alpha=" + dv5Var2.getAlpha() + ", windowVisibility=" + dv5Var2.getWindowVisibility() + "}");
                            qu9Var3.P();
                            qu9Var3.I0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    qu9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) qu9Var3.J0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + qu9.d(qu9Var3.N0, qu9Var3.M0) + ", min=" + (((float) qu9Var3.P0) / 1000000.0f) + ", max=" + (((float) qu9Var3.Q0) / 1000000.0f) + ", jitter=" + qu9.V(qu9Var3.O0, qu9Var3.N0, qu9Var3.M0) + "}, gaps={over50ms=" + qu9Var3.R0 + ", over100ms=" + qu9Var3.S0 + "}, nonMonotonicTimestamps=" + qu9Var3.W0 + ", viewState={shown=" + dv5Var2.isShown() + ", alpha=" + dv5Var2.getAlpha() + ", windowVisibility=" + dv5Var2.getWindowVisibility() + "}");
                    qu9Var3.P();
                    qu9Var3.I0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                v6d v6dVar = (v6d) this.b;
                if (v6dVar.r == 1) {
                    v6dVar.n.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 13));
                    v6dVar.n.invalidate();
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
