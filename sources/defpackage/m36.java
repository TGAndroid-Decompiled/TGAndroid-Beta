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
public final class m36 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public m36(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                o36 o36Var = (o36) this.b;
                if (o36Var.M == null && surfaceTexture != null) {
                    o36Var.M = new n36(o36Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    o36Var.M.postRunnable(new ff5(this, (byte) 22));
                    n36 n36Var = o36Var.M;
                    n36Var.postRunnable(n36Var.x);
                    return;
                }
                return;
            case 1:
                xt8 xt8Var = (xt8) this.b;
                EglRenderer eglRenderer = xt8Var.a;
                if (!xt8Var.c && xt8Var.b != surfaceTexture) {
                    xt8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                o3a o3aVar = (o3a) this.b;
                r3a r3aVar = o3aVar.j;
                r3aVar.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = o3aVar.n;
                if (o3aVar.V && handler != null && o3aVar.c.isAvailable()) {
                    handler.post(new c3a(o3aVar, (byte) 1));
                    return;
                }
                return;
            case 3:
                a7b a7bVar = (a7b) this.b;
                if (a7bVar.f == null) {
                    z6b z6bVar = new z6b(a7bVar, surfaceTexture, i, i2, new y6b(a7bVar, (byte) 1));
                    a7bVar.f = z6bVar;
                    z6bVar.start();
                    return;
                }
                return;
            case 4:
                ((l5c) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final r5c r5cVar = (r5c) this.b;
                ArrayList arrayList = r5cVar.c;
                p5c p5cVar = r5cVar.a;
                if (p5cVar != null) {
                    p5cVar.g();
                    r5cVar.a = null;
                }
                p5c p5cVar2 = new p5c(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        r5c r5cVar2 = r5cVar;
                        switch (b) {
                            case 0:
                                r5cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = r5c.f;
                                Runnable runnable = r5cVar2.d;
                                if (runnable != null) {
                                    r5cVar2.e = true;
                                    r5cVar2.d = null;
                                    r5c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        r5c r5cVar2 = r5cVar;
                        switch (b) {
                            case 0:
                                r5cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = r5c.f;
                                Runnable runnable = r5cVar2.d;
                                if (runnable != null) {
                                    r5cVar2.e = true;
                                    r5cVar2.d = null;
                                    r5c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                r5cVar.a = p5cVar2;
                p5cVar2.a = w84.l(r5cVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        q5c q5cVar = (q5c) arrayList.get(i3);
                        Bitmap bitmap = q5cVar.e;
                        if (bitmap != null) {
                            r5cVar.a.c(q5cVar.f, bitmap, q5cVar.c, q5cVar.d);
                        } else {
                            ArrayList arrayList2 = q5cVar.b;
                            p5c p5cVar3 = r5cVar.a;
                            if (arrayList2 != null) {
                                p5cVar3.d(arrayList2, q5cVar.d);
                            } else {
                                p5cVar3.b(q5cVar.g, q5cVar.a, q5cVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(r5cVar.b);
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
                o36 o36Var = (o36) this.b;
                n36 n36Var = o36Var.M;
                if (n36Var != null) {
                    n36Var.postRunnable(new ff5(n36Var, (byte) 24));
                    o36Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                r3a r3aVar = ((o3a) this.b).j;
                r3aVar.b("preview surface destroyed: active=" + ((o3a) this.b).V);
                if (((o3a) this.b).V) {
                    ((o3a) this.b).P(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                z6b z6bVar = ((a7b) this.b).f;
                if (z6bVar != null) {
                    z6bVar.a = false;
                    ((a7b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((l5c) this.b).c.f(null, true);
                return false;
            case 5:
                r5c r5cVar = (r5c) this.b;
                p5c p5cVar = r5cVar.a;
                if (p5cVar != null) {
                    p5cVar.g();
                    r5cVar.a = null;
                }
                Runnable runnable = r5cVar.d;
                if (runnable != null) {
                    r5cVar.d = null;
                    r5c.b(runnable);
                }
                return false;
            default:
                vjd vjdVar = (vjd) this.b;
                TextureView textureView = vjdVar.d;
                if (!vjdVar.W) {
                    return true;
                }
                if (vjdVar.d0) {
                    vjdVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                vjdVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((o36) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                xt8 xt8Var = (xt8) this.b;
                if (i > 0 && i2 > 0) {
                    xt8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                o3a o3aVar = (o3a) this.b;
                r3a r3aVar = o3aVar.j;
                r3aVar.b("preview surface size changed: view=" + i + "x" + i2);
                o3aVar.d0();
                return;
            case 3:
                z6b z6bVar = ((a7b) this.b).f;
                if (z6bVar != null) {
                    synchronized (z6bVar.e) {
                        z6bVar.f = true;
                        z6bVar.h = i;
                        z6bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                p5c p5cVar = ((r5c) this.b).a;
                if (p5cVar != null && (handler = p5cVar.getHandler()) != null && p5cVar.b.get()) {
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
                g4a g4aVar = ((o3a) this.b).v;
                if (g4aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = g4aVar.H1;
                    if (j4 != 0 && timestamp >= j4) {
                        g4aVar.I1 = true;
                    }
                    if (g4aVar.C1) {
                        g4aVar.P1++;
                        if (timestamp != g4aVar.R1) {
                            g4aVar.Q1++;
                        }
                        g4aVar.R1 = timestamp;
                    }
                }
                if (((o3a) this.b).Y) {
                    ((o3a) this.b).Y = false;
                    r3a r3aVar = ((o3a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((o3a) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(o3a.y(((o3a) this.b).I0));
                    r3aVar.b(sb.toString());
                    r5a r5aVar = (r5a) ((o3a) this.b).k.b;
                    Handler handler = r5aVar.i;
                    kn4 kn4Var = r5aVar.d;
                    Objects.requireNonNull(kn4Var);
                    handler.post(new h5a(kn4Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                o3a o3aVar = (o3a) this.b;
                if (!o3aVar.B1 && o3aVar.e0) {
                    o3a o3aVar2 = (o3a) this.b;
                    o3aVar2.B1 = true;
                    r5a r5aVar2 = (r5a) o3aVar2.k.b;
                    Handler handler2 = r5aVar2.i;
                    kn4 kn4Var2 = r5aVar2.d;
                    Objects.requireNonNull(kn4Var2);
                    handler2.post(new h5a(kn4Var2, (byte) 1));
                }
                o3a o3aVar3 = (o3a) this.b;
                if (o3aVar3.J0 == 0) {
                    o3aVar3.J0 = elapsedRealtimeNanos;
                    r3a r3aVar2 = o3aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((o3a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((o3a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    i26 i26Var = ((o3a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(i26Var.getWidth(), i26Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((o3a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((o3a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((o3a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((o3a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((o3a) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((o3a) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    r3aVar2.b(sb2.toString());
                }
                o3a o3aVar4 = (o3a) this.b;
                long j5 = o3aVar4.L0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    o3aVar4.N0++;
                    o3aVar4.O0 += j6;
                    j2 = 1;
                    double d = j6;
                    o3aVar4.P0 = (d * d) + o3aVar4.P0;
                    long j7 = o3aVar4.Q0;
                    if (j7 == 0 || j6 < j7) {
                        o3aVar4.Q0 = j6;
                    }
                    o3aVar4.R0 = Math.max(o3aVar4.R0, j6);
                    if (j6 > 50000000) {
                        o3aVar4.S0++;
                    }
                    if (j6 > 100000000) {
                        o3aVar4.T0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                o3a o3aVar5 = (o3a) this.b;
                o3aVar5.L0 = elapsedRealtimeNanos;
                long j8 = o3aVar5.M0;
                if (timestamp2 > j8) {
                    if (o3aVar5.V0 == j) {
                        o3aVar5.V0 = timestamp2;
                    }
                    o3aVar5.W0 = timestamp2;
                    o3aVar5.U0 += j2;
                } else if (j8 != j) {
                    o3aVar5.X0 += j2;
                }
                o3aVar5.M0 = timestamp2;
                o3aVar5.K0 += j2;
                if (elapsedRealtimeNanos - o3aVar5.J0 >= 5000000000L) {
                    i26 i26Var2 = o3aVar5.c;
                    long j9 = o3aVar5.W0 - o3aVar5.V0;
                    if (j9 > j) {
                        long j10 = o3aVar5.U0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            o3aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) o3aVar5.K0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + o3a.d(o3aVar5.O0, o3aVar5.N0) + ", min=" + (((float) o3aVar5.Q0) / 1000000.0f) + ", max=" + (((float) o3aVar5.R0) / 1000000.0f) + ", jitter=" + o3a.W(o3aVar5.P0, o3aVar5.O0, o3aVar5.N0) + "}, gaps={over50ms=" + o3aVar5.S0 + ", over100ms=" + o3aVar5.T0 + "}, nonMonotonicTimestamps=" + o3aVar5.X0 + ", viewState={shown=" + i26Var2.isShown() + ", alpha=" + i26Var2.getAlpha() + ", windowVisibility=" + i26Var2.getWindowVisibility() + "}");
                            o3aVar5.R();
                            o3aVar5.J0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    o3aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) o3aVar5.K0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + o3a.d(o3aVar5.O0, o3aVar5.N0) + ", min=" + (((float) o3aVar5.Q0) / 1000000.0f) + ", max=" + (((float) o3aVar5.R0) / 1000000.0f) + ", jitter=" + o3a.W(o3aVar5.P0, o3aVar5.O0, o3aVar5.N0) + "}, gaps={over50ms=" + o3aVar5.S0 + ", over100ms=" + o3aVar5.T0 + "}, nonMonotonicTimestamps=" + o3aVar5.X0 + ", viewState={shown=" + i26Var2.isShown() + ", alpha=" + i26Var2.getAlpha() + ", windowVisibility=" + i26Var2.getWindowVisibility() + "}");
                    o3aVar5.R();
                    o3aVar5.J0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                vjd vjdVar = (vjd) this.b;
                if (vjdVar.r == 1) {
                    vjdVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    vjdVar.n.invalidate();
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
