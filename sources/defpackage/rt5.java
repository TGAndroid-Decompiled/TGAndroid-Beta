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
public final class rt5 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public rt5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                tt5 tt5Var = (tt5) this.b;
                if (tt5Var.J == null && surfaceTexture != null) {
                    tt5Var.J = new st5(tt5Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    tt5Var.J.postRunnable(new na5(this, (byte) 19));
                    st5 st5Var = tt5Var.J;
                    st5Var.postRunnable(st5Var.x);
                    return;
                }
                return;
            case 1:
                vg8 vg8Var = (vg8) this.b;
                EglRenderer eglRenderer = vg8Var.a;
                if (!vg8Var.c && vg8Var.b != surfaceTexture) {
                    vg8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                iq9 iq9Var = (iq9) this.b;
                mq9 mq9Var = iq9Var.j;
                mq9Var.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = iq9Var.n;
                if (iq9Var.U && handler != null && iq9Var.c.isAvailable()) {
                    handler.post(new xp9(iq9Var, (byte) 1));
                    return;
                }
                return;
            case 3:
                hsa hsaVar = (hsa) this.b;
                if (hsaVar.f == null) {
                    gsa gsaVar = new gsa(hsaVar, surfaceTexture, i, i2, new fsa(hsaVar, (byte) 1));
                    hsaVar.f = gsaVar;
                    gsaVar.start();
                    return;
                }
                return;
            case 4:
                ((cqb) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final iqb iqbVar = (iqb) this.b;
                ArrayList arrayList = iqbVar.c;
                gqb gqbVar = iqbVar.a;
                if (gqbVar != null) {
                    gqbVar.g();
                    iqbVar.a = null;
                }
                gqb gqbVar2 = new gqb(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        iqb iqbVar2 = iqbVar;
                        switch (b) {
                            case 0:
                                iqbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = iqb.f;
                                Runnable runnable = iqbVar2.d;
                                if (runnable != null) {
                                    iqbVar2.e = true;
                                    iqbVar2.d = null;
                                    iqb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        iqb iqbVar2 = iqbVar;
                        switch (b) {
                            case 0:
                                iqbVar2.invalidate();
                                return;
                            default:
                                Boolean bool = iqb.f;
                                Runnable runnable = iqbVar2.d;
                                if (runnable != null) {
                                    iqbVar2.e = true;
                                    iqbVar2.d = null;
                                    iqb.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                iqbVar.a = gqbVar2;
                gqbVar2.a = h44.l(iqbVar.getContext()).h();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        hqb hqbVar = (hqb) arrayList.get(i3);
                        Bitmap bitmap = hqbVar.e;
                        if (bitmap != null) {
                            iqbVar.a.c(hqbVar.f, bitmap, hqbVar.c, hqbVar.d);
                        } else {
                            ArrayList arrayList2 = hqbVar.b;
                            gqb gqbVar3 = iqbVar.a;
                            if (arrayList2 != null) {
                                gqbVar3.d(arrayList2, hqbVar.d);
                            } else {
                                gqbVar3.b(hqbVar.g, hqbVar.a, hqbVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(iqbVar.b);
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
                tt5 tt5Var = (tt5) this.b;
                st5 st5Var = tt5Var.J;
                if (st5Var != null) {
                    st5Var.postRunnable(new na5(st5Var, (byte) 21));
                    tt5Var.J = null;
                }
                return true;
            case 1:
                break;
            case 2:
                mq9 mq9Var = ((iq9) this.b).j;
                mq9Var.b("preview surface destroyed: active=" + ((iq9) this.b).U);
                if (((iq9) this.b).U) {
                    ((iq9) this.b).M(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                gsa gsaVar = ((hsa) this.b).f;
                if (gsaVar != null) {
                    gsaVar.a = false;
                    ((hsa) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((cqb) this.b).c.f(null, true);
                return false;
            case 5:
                iqb iqbVar = (iqb) this.b;
                gqb gqbVar = iqbVar.a;
                if (gqbVar != null) {
                    gqbVar.g();
                    iqbVar.a = null;
                }
                Runnable runnable = iqbVar.d;
                if (runnable != null) {
                    iqbVar.d = null;
                    iqb.b(runnable);
                }
                return false;
            default:
                p1d p1dVar = (p1d) this.b;
                TextureView textureView = p1dVar.d;
                if (!p1dVar.T) {
                    return true;
                }
                if (p1dVar.a0) {
                    p1dVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                p1dVar.T = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((tt5) this.b).J != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                vg8 vg8Var = (vg8) this.b;
                if (i > 0 && i2 > 0) {
                    vg8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                iq9 iq9Var = (iq9) this.b;
                mq9 mq9Var = iq9Var.j;
                mq9Var.b("preview surface size changed: view=" + i + "x" + i2);
                iq9Var.a0();
                return;
            case 3:
                gsa gsaVar = ((hsa) this.b).f;
                if (gsaVar != null) {
                    synchronized (gsaVar.e) {
                        gsaVar.f = true;
                        gsaVar.h = i;
                        gsaVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                gqb gqbVar = ((iqb) this.b).a;
                if (gqbVar != null && (handler = gqbVar.getHandler()) != null && gqbVar.b.get()) {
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
                if (((iq9) this.b).X) {
                    ((iq9) this.b).X = false;
                    mq9 mq9Var = ((iq9) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((iq9) this.b).k0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(iq9.x(((iq9) this.b).F0));
                    mq9Var.b(sb.toString());
                    bs9 bs9Var = (bs9) ((iq9) this.b).k.b;
                    Handler handler = bs9Var.i;
                    dj4 dj4Var = bs9Var.d;
                    Objects.requireNonNull(dj4Var);
                    handler.post(new j89(dj4Var, (byte) 19));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp = surfaceTexture.getTimestamp();
                iq9 iq9Var = (iq9) this.b;
                if (iq9Var.G0 == 0) {
                    iq9Var.G0 = elapsedRealtimeNanos;
                    mq9 mq9Var2 = iq9Var.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((iq9) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((iq9) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    ps5 ps5Var = ((iq9) this.b).c;
                    sb2.append(Math.max(1, Math.min(720, Math.min(ps5Var.getWidth(), ps5Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((iq9) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((iq9) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((iq9) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((iq9) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((iq9) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((iq9) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    mq9Var2.b(sb2.toString());
                }
                iq9 iq9Var2 = (iq9) this.b;
                long j4 = iq9Var2.I0;
                if (j4 != 0) {
                    long j5 = elapsedRealtimeNanos - j4;
                    j = 0;
                    iq9Var2.K0++;
                    iq9Var2.L0 += j5;
                    j2 = 1;
                    double d = j5;
                    iq9Var2.M0 = (d * d) + iq9Var2.M0;
                    long j6 = iq9Var2.N0;
                    if (j6 == 0 || j5 < j6) {
                        iq9Var2.N0 = j5;
                    }
                    iq9Var2.O0 = Math.max(iq9Var2.O0, j5);
                    if (j5 > 50000000) {
                        iq9Var2.P0++;
                    }
                    if (j5 > 100000000) {
                        iq9Var2.Q0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                iq9 iq9Var3 = (iq9) this.b;
                iq9Var3.I0 = elapsedRealtimeNanos;
                long j7 = iq9Var3.J0;
                if (timestamp > j7) {
                    if (iq9Var3.S0 == j) {
                        iq9Var3.S0 = timestamp;
                    }
                    iq9Var3.T0 = timestamp;
                    iq9Var3.R0 += j2;
                } else if (j7 != j) {
                    iq9Var3.U0 += j2;
                }
                iq9Var3.J0 = timestamp;
                iq9Var3.H0 += j2;
                if (elapsedRealtimeNanos - iq9Var3.G0 >= 5000000000L) {
                    ps5 ps5Var2 = iq9Var3.c;
                    long j8 = iq9Var3.T0 - iq9Var3.S0;
                    if (j8 > j) {
                        long j9 = iq9Var3.R0;
                        if (j9 > j2) {
                            f = (((float) (j9 - j2)) * 1.0E9f) / ((float) j8);
                            iq9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) iq9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + iq9.d(iq9Var3.L0, iq9Var3.K0) + ", min=" + (((float) iq9Var3.N0) / 1000000.0f) + ", max=" + (((float) iq9Var3.O0) / 1000000.0f) + ", jitter=" + iq9.U(iq9Var3.M0, iq9Var3.L0, iq9Var3.K0) + "}, gaps={over50ms=" + iq9Var3.P0 + ", over100ms=" + iq9Var3.Q0 + "}, nonMonotonicTimestamps=" + iq9Var3.U0 + ", viewState={shown=" + ps5Var2.isShown() + ", alpha=" + ps5Var2.getAlpha() + ", windowVisibility=" + ps5Var2.getWindowVisibility() + "}");
                            iq9Var3.O();
                            iq9Var3.G0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    iq9Var3.j.b("preview frame delivery: callbackFps=" + ((((float) iq9Var3.H0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + iq9.d(iq9Var3.L0, iq9Var3.K0) + ", min=" + (((float) iq9Var3.N0) / 1000000.0f) + ", max=" + (((float) iq9Var3.O0) / 1000000.0f) + ", jitter=" + iq9.U(iq9Var3.M0, iq9Var3.L0, iq9Var3.K0) + "}, gaps={over50ms=" + iq9Var3.P0 + ", over100ms=" + iq9Var3.Q0 + "}, nonMonotonicTimestamps=" + iq9Var3.U0 + ", viewState={shown=" + ps5Var2.isShown() + ", alpha=" + ps5Var2.getAlpha() + ", windowVisibility=" + ps5Var2.getWindowVisibility() + "}");
                    iq9Var3.O();
                    iq9Var3.G0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                p1d p1dVar = (p1d) this.b;
                if (p1dVar.r == 1) {
                    p1dVar.n.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 13));
                    p1dVar.n.invalidate();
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
