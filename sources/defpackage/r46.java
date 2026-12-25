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
public final class r46 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public r46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                t46 t46Var = (t46) this.b;
                if (t46Var.M == null && surfaceTexture != null) {
                    t46Var.M = new s46(t46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    t46Var.M.postRunnable(new q46(this, (byte) 0));
                    s46 s46Var = t46Var.M;
                    s46Var.postRunnable(s46Var.x);
                    return;
                }
                return;
            case 1:
                ju8 ju8Var = (ju8) this.b;
                EglRenderer eglRenderer = ju8Var.a;
                if (!ju8Var.c && ju8Var.b != surfaceTexture) {
                    ju8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                c4a c4aVar = (c4a) this.b;
                f4a f4aVar = c4aVar.j;
                f4aVar.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = c4aVar.n;
                if (c4aVar.V && handler != null && c4aVar.c.isAvailable()) {
                    handler.post(new q3a(c4aVar, (byte) 1));
                    return;
                }
                return;
            case 3:
                y7b y7bVar = (y7b) this.b;
                if (y7bVar.f == null) {
                    x7b x7bVar = new x7b(y7bVar, surfaceTexture, i, i2, new w7b(y7bVar, (byte) 1));
                    y7bVar.f = x7bVar;
                    x7bVar.start();
                    return;
                }
                return;
            case 4:
                ((g6c) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final m6c m6cVar = (m6c) this.b;
                ArrayList arrayList = m6cVar.c;
                k6c k6cVar = m6cVar.a;
                if (k6cVar != null) {
                    k6cVar.g();
                    m6cVar.a = null;
                }
                k6c k6cVar2 = new k6c(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        m6c m6cVar2 = m6cVar;
                        switch (b) {
                            case 0:
                                m6cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = m6c.f;
                                Runnable runnable = m6cVar2.d;
                                if (runnable != null) {
                                    m6cVar2.e = true;
                                    m6cVar2.d = null;
                                    m6c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        m6c m6cVar2 = m6cVar;
                        switch (b) {
                            case 0:
                                m6cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = m6c.f;
                                Runnable runnable = m6cVar2.d;
                                if (runnable != null) {
                                    m6cVar2.e = true;
                                    m6cVar2.d = null;
                                    m6c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                m6cVar.a = k6cVar2;
                k6cVar2.a = ba4.l(m6cVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        l6c l6cVar = (l6c) arrayList.get(i3);
                        Bitmap bitmap = l6cVar.e;
                        if (bitmap != null) {
                            m6cVar.a.c(l6cVar.f, bitmap, l6cVar.c, l6cVar.d);
                        } else {
                            ArrayList arrayList2 = l6cVar.b;
                            k6c k6cVar3 = m6cVar.a;
                            if (arrayList2 != null) {
                                k6cVar3.d(arrayList2, l6cVar.d);
                            } else {
                                k6cVar3.b(l6cVar.g, l6cVar.a, l6cVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(m6cVar.b);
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
                t46 t46Var = (t46) this.b;
                s46 s46Var = t46Var.M;
                if (s46Var != null) {
                    s46Var.postRunnable(new q46(s46Var, (byte) 2));
                    t46Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                f4a f4aVar = ((c4a) this.b).j;
                f4aVar.b("preview surface destroyed: active=" + ((c4a) this.b).V + ", stopping=" + ((c4a) this.b).Z);
                if (((c4a) this.b).V && !((c4a) this.b).Z) {
                    ((c4a) this.b).R(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                x7b x7bVar = ((y7b) this.b).f;
                if (x7bVar != null) {
                    x7bVar.a = false;
                    ((y7b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((g6c) this.b).c.f(null, true);
                return false;
            case 5:
                m6c m6cVar = (m6c) this.b;
                k6c k6cVar = m6cVar.a;
                if (k6cVar != null) {
                    k6cVar.g();
                    m6cVar.a = null;
                }
                Runnable runnable = m6cVar.d;
                if (runnable != null) {
                    m6cVar.d = null;
                    m6c.b(runnable);
                }
                return false;
            default:
                bld bldVar = (bld) this.b;
                TextureView textureView = bldVar.d;
                if (!bldVar.W) {
                    return true;
                }
                if (bldVar.d0) {
                    bldVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                bldVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((t46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                ju8 ju8Var = (ju8) this.b;
                if (i > 0 && i2 > 0) {
                    ju8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                c4a c4aVar = (c4a) this.b;
                f4a f4aVar = c4aVar.j;
                f4aVar.b("preview surface size changed: view=" + i + "x" + i2);
                c4aVar.f0();
                return;
            case 3:
                x7b x7bVar = ((y7b) this.b).f;
                if (x7bVar != null) {
                    synchronized (x7bVar.e) {
                        x7bVar.f = true;
                        x7bVar.h = i;
                        x7bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                k6c k6cVar = ((m6c) this.b).a;
                if (k6cVar != null && (handler = k6cVar.getHandler()) != null && k6cVar.b.get()) {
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
                u4a u4aVar = ((c4a) this.b).v;
                if (u4aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = u4aVar.I1;
                    if (j4 != 0 && timestamp >= j4) {
                        u4aVar.J1 = true;
                    }
                    if (u4aVar.D1) {
                        u4aVar.Q1++;
                        if (timestamp != u4aVar.S1) {
                            u4aVar.R1++;
                        }
                        u4aVar.S1 = timestamp;
                    }
                }
                if (((c4a) this.b).Y) {
                    ((c4a) this.b).Y = false;
                    f4a f4aVar = ((c4a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((c4a) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(c4a.y(((c4a) this.b).J0));
                    f4aVar.b(sb.toString());
                    f6a f6aVar = (f6a) ((c4a) this.b).k.b;
                    Handler handler = f6aVar.i;
                    mo4 mo4Var = f6aVar.d;
                    Objects.requireNonNull(mo4Var);
                    handler.post(new v5a(mo4Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                c4a c4aVar = (c4a) this.b;
                if (!c4aVar.C1 && c4aVar.e0) {
                    c4a c4aVar2 = (c4a) this.b;
                    c4aVar2.C1 = true;
                    f6a f6aVar2 = (f6a) c4aVar2.k.b;
                    Handler handler2 = f6aVar2.i;
                    mo4 mo4Var2 = f6aVar2.d;
                    Objects.requireNonNull(mo4Var2);
                    handler2.post(new v5a(mo4Var2, (byte) 1));
                }
                c4a c4aVar3 = (c4a) this.b;
                if (c4aVar3.K0 == 0) {
                    c4aVar3.K0 = elapsedRealtimeNanos;
                    f4a f4aVar2 = c4aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((c4a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((c4a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    l36 l36Var = ((c4a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(l36Var.getWidth(), l36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((c4a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((c4a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((c4a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((c4a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((c4a) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((c4a) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    f4aVar2.b(sb2.toString());
                }
                c4a c4aVar4 = (c4a) this.b;
                long j5 = c4aVar4.M0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    c4aVar4.O0++;
                    c4aVar4.P0 += j6;
                    j2 = 1;
                    double d = j6;
                    c4aVar4.Q0 = (d * d) + c4aVar4.Q0;
                    long j7 = c4aVar4.R0;
                    if (j7 == 0 || j6 < j7) {
                        c4aVar4.R0 = j6;
                    }
                    c4aVar4.S0 = Math.max(c4aVar4.S0, j6);
                    if (j6 > 50000000) {
                        c4aVar4.T0++;
                    }
                    if (j6 > 100000000) {
                        c4aVar4.U0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                c4a c4aVar5 = (c4a) this.b;
                c4aVar5.M0 = elapsedRealtimeNanos;
                long j8 = c4aVar5.N0;
                if (timestamp2 > j8) {
                    if (c4aVar5.W0 == j) {
                        c4aVar5.W0 = timestamp2;
                    }
                    c4aVar5.X0 = timestamp2;
                    c4aVar5.V0 += j2;
                } else if (j8 != j) {
                    c4aVar5.Y0 += j2;
                }
                c4aVar5.N0 = timestamp2;
                c4aVar5.L0 += j2;
                if (elapsedRealtimeNanos - c4aVar5.K0 >= 5000000000L) {
                    l36 l36Var2 = c4aVar5.c;
                    long j9 = c4aVar5.X0 - c4aVar5.W0;
                    if (j9 > j) {
                        long j10 = c4aVar5.V0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            c4aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) c4aVar5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + c4a.d(c4aVar5.P0, c4aVar5.O0) + ", min=" + (((float) c4aVar5.R0) / 1000000.0f) + ", max=" + (((float) c4aVar5.S0) / 1000000.0f) + ", jitter=" + c4a.Y(c4aVar5.Q0, c4aVar5.P0, c4aVar5.O0) + "}, gaps={over50ms=" + c4aVar5.T0 + ", over100ms=" + c4aVar5.U0 + "}, nonMonotonicTimestamps=" + c4aVar5.Y0 + ", viewState={shown=" + l36Var2.isShown() + ", alpha=" + l36Var2.getAlpha() + ", windowVisibility=" + l36Var2.getWindowVisibility() + "}");
                            c4aVar5.T();
                            c4aVar5.K0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    c4aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) c4aVar5.L0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + c4a.d(c4aVar5.P0, c4aVar5.O0) + ", min=" + (((float) c4aVar5.R0) / 1000000.0f) + ", max=" + (((float) c4aVar5.S0) / 1000000.0f) + ", jitter=" + c4a.Y(c4aVar5.Q0, c4aVar5.P0, c4aVar5.O0) + "}, gaps={over50ms=" + c4aVar5.T0 + ", over100ms=" + c4aVar5.U0 + "}, nonMonotonicTimestamps=" + c4aVar5.Y0 + ", viewState={shown=" + l36Var2.isShown() + ", alpha=" + l36Var2.getAlpha() + ", windowVisibility=" + l36Var2.getWindowVisibility() + "}");
                    c4aVar5.T();
                    c4aVar5.K0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                bld bldVar = (bld) this.b;
                if (bldVar.r == 1) {
                    bldVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    bldVar.n.invalidate();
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
