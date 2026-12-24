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
public final class t46 implements TextureView.SurfaceTextureListener {
    public final byte a;
    public final Object b;

    public t46(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        switch (this.a) {
            case 0:
                w46 w46Var = (w46) this.b;
                if (w46Var.M == null && surfaceTexture != null) {
                    w46Var.M = new v46(w46Var, surfaceTexture);
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    w46Var.M.postRunnable(new rb5(this, (byte) 28));
                    v46 v46Var = w46Var.M;
                    v46Var.postRunnable(v46Var.x);
                    return;
                }
                return;
            case 1:
                jv8 jv8Var = (jv8) this.b;
                EglRenderer eglRenderer = jv8Var.a;
                if (!jv8Var.c && jv8Var.b != surfaceTexture) {
                    jv8Var.b = surfaceTexture;
                    if (i > 0 && i2 > 0) {
                        eglRenderer.setLayoutAspectRatio(i / i2);
                    }
                    eglRenderer.createEglSurface(surfaceTexture);
                    return;
                }
                return;
            case 2:
                d5a d5aVar = (d5a) this.b;
                g5a g5aVar = d5aVar.j;
                g5aVar.b("preview surface available: view=" + i + "x" + i2);
                Handler handler = d5aVar.n;
                if (d5aVar.V && handler != null && d5aVar.c.isAvailable()) {
                    handler.post(new r4a(d5aVar, (byte) 1));
                    return;
                }
                return;
            case 3:
                x8b x8bVar = (x8b) this.b;
                if (x8bVar.f == null) {
                    w8b w8bVar = new w8b(x8bVar, surfaceTexture, i, i2, new v8b(x8bVar, (byte) 1));
                    x8bVar.f = w8bVar;
                    w8bVar.start();
                    return;
                }
                return;
            case 4:
                ((n7c) this.b).c.a(surfaceTexture, true);
                return;
            case 5:
                final t7c t7cVar = (t7c) this.b;
                ArrayList arrayList = t7cVar.c;
                r7c r7cVar = t7cVar.a;
                if (r7cVar != null) {
                    r7cVar.g();
                    t7cVar.a = null;
                }
                r7c r7cVar2 = new r7c(surfaceTexture, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        t7c t7cVar2 = t7cVar;
                        switch (b) {
                            case 0:
                                t7cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = t7c.f;
                                Runnable runnable = t7cVar2.d;
                                if (runnable != null) {
                                    t7cVar2.e = true;
                                    t7cVar2.d = null;
                                    t7c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r2;
                        t7c t7cVar2 = t7cVar;
                        switch (b) {
                            case 0:
                                t7cVar2.invalidate();
                                return;
                            default:
                                Boolean bool = t7c.f;
                                Runnable runnable = t7cVar2.d;
                                if (runnable != null) {
                                    t7cVar2.e = true;
                                    t7cVar2.d = null;
                                    t7c.b(runnable);
                                    return;
                                }
                                return;
                        }
                    }
                }, i, i2);
                t7cVar.a = r7cVar2;
                r7cVar2.a = da4.l(t7cVar.getContext()).i();
                if (!arrayList.isEmpty()) {
                    for (int i3 = 0; i3 < arrayList.size(); i3++) {
                        s7c s7cVar = (s7c) arrayList.get(i3);
                        Bitmap bitmap = s7cVar.e;
                        if (bitmap != null) {
                            t7cVar.a.c(s7cVar.f, bitmap, s7cVar.c, s7cVar.d);
                        } else {
                            ArrayList arrayList2 = s7cVar.b;
                            r7c r7cVar3 = t7cVar.a;
                            if (arrayList2 != null) {
                                r7cVar3.d(arrayList2, s7cVar.d);
                            } else {
                                r7cVar3.b(s7cVar.g, s7cVar.a, s7cVar.d);
                            }
                        }
                    }
                    arrayList.clear();
                    Choreographer.getInstance().postFrameCallback(t7cVar.b);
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
                w46 w46Var = (w46) this.b;
                v46 v46Var = w46Var.M;
                if (v46Var != null) {
                    v46Var.postRunnable(new u46(v46Var, (byte) 0));
                    w46Var.M = null;
                }
                return true;
            case 1:
                break;
            case 2:
                g5a g5aVar = ((d5a) this.b).j;
                g5aVar.b("preview surface destroyed: active=" + ((d5a) this.b).V);
                if (((d5a) this.b).V) {
                    ((d5a) this.b).P(new IllegalStateException("Preview SurfaceTexture was destroyed"));
                    break;
                }
                break;
            case 3:
                w8b w8bVar = ((x8b) this.b).f;
                if (w8bVar != null) {
                    w8bVar.a = false;
                    ((x8b) this.b).f = null;
                }
                return true;
            case 4:
                ThreadUtils.checkIsOnMainThread();
                ((n7c) this.b).c.f(null, true);
                return false;
            case 5:
                t7c t7cVar = (t7c) this.b;
                r7c r7cVar = t7cVar.a;
                if (r7cVar != null) {
                    r7cVar.g();
                    t7cVar.a = null;
                }
                Runnable runnable = t7cVar.d;
                if (runnable != null) {
                    t7cVar.d = null;
                    t7c.b(runnable);
                }
                return false;
            default:
                kmd kmdVar = (kmd) this.b;
                TextureView textureView = kmdVar.d;
                if (!kmdVar.W) {
                    return true;
                }
                if (kmdVar.d0) {
                    kmdVar.r = (byte) 2;
                }
                textureView.setSurfaceTexture(surfaceTexture);
                textureView.setVisibility(0);
                kmdVar.W = false;
                return false;
        }
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Handler handler;
        switch (this.a) {
            case 0:
                if (((w46) this.b).M != null) {
                    Intro.onSurfaceChanged(i, i2, Math.min(i / 150.0f, i2 / 150.0f), 0);
                    return;
                }
                return;
            case 1:
                jv8 jv8Var = (jv8) this.b;
                if (i > 0 && i2 > 0) {
                    jv8Var.a.setLayoutAspectRatio(i / i2);
                    return;
                }
                return;
            case 2:
                d5a d5aVar = (d5a) this.b;
                g5a g5aVar = d5aVar.j;
                g5aVar.b("preview surface size changed: view=" + i + "x" + i2);
                d5aVar.d0();
                return;
            case 3:
                w8b w8bVar = ((x8b) this.b).f;
                if (w8bVar != null) {
                    synchronized (w8bVar.e) {
                        w8bVar.f = true;
                        w8bVar.h = i;
                        w8bVar.n = i2;
                    }
                    return;
                }
                return;
            case 4:
                return;
            case 5:
                r7c r7cVar = ((t7c) this.b).a;
                if (r7cVar != null && (handler = r7cVar.getHandler()) != null && r7cVar.b.get()) {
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
                v5a v5aVar = ((d5a) this.b).v;
                if (v5aVar != null) {
                    long timestamp = surfaceTexture.getTimestamp();
                    long j4 = v5aVar.I1;
                    if (j4 != 0 && timestamp >= j4) {
                        v5aVar.J1 = true;
                    }
                    if (v5aVar.D1) {
                        v5aVar.Q1++;
                        if (timestamp != v5aVar.S1) {
                            v5aVar.R1++;
                        }
                        v5aVar.S1 = timestamp;
                    }
                }
                if (((d5a) this.b).Y) {
                    ((d5a) this.b).Y = false;
                    g5a g5aVar = ((d5a) this.b).j;
                    StringBuilder sb = new StringBuilder("camera switch first preview frame: path=");
                    if (((d5a) this.b).n0) {
                        str = "DUAL_ACTIVE";
                    } else {
                        str = "SEQUENTIAL";
                    }
                    sb.append(str);
                    sb.append(", totalElapsedMs=");
                    sb.append(d5a.y(((d5a) this.b).I0));
                    g5aVar.b(sb.toString());
                    f7a f7aVar = (f7a) ((d5a) this.b).k.b;
                    Handler handler = f7aVar.i;
                    oo4 oo4Var = f7aVar.d;
                    Objects.requireNonNull(oo4Var);
                    handler.post(new v6a(oo4Var, (byte) 0));
                }
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long timestamp2 = surfaceTexture.getTimestamp();
                d5a d5aVar = (d5a) this.b;
                if (!d5aVar.B1 && d5aVar.e0) {
                    d5a d5aVar2 = (d5a) this.b;
                    d5aVar2.B1 = true;
                    f7a f7aVar2 = (f7a) d5aVar2.k.b;
                    Handler handler2 = f7aVar2.i;
                    oo4 oo4Var2 = f7aVar2.d;
                    Objects.requireNonNull(oo4Var2);
                    handler2.post(new v6a(oo4Var2, (byte) 1));
                }
                d5a d5aVar3 = (d5a) this.b;
                if (d5aVar3.J0 == 0) {
                    d5aVar3.J0 = elapsedRealtimeNanos;
                    g5a g5aVar2 = d5aVar3.j;
                    StringBuilder sb2 = new StringBuilder("preview frame delivery started: thread=");
                    sb2.append(Thread.currentThread().getName());
                    sb2.append(", view=");
                    sb2.append(((d5a) this.b).c.getWidth());
                    sb2.append("x");
                    sb2.append(((d5a) this.b).c.getHeight());
                    sb2.append(", buffer=");
                    p36 p36Var = ((d5a) this.b).c;
                    sb2.append(Math.max(1, Math.min(1080, Math.min(p36Var.getWidth(), p36Var.getHeight()))));
                    sb2.append(", attached=");
                    sb2.append(((d5a) this.b).c.isAttachedToWindow());
                    sb2.append(", shown=");
                    sb2.append(((d5a) this.b).c.isShown());
                    sb2.append(", alpha=");
                    sb2.append(((d5a) this.b).c.getAlpha());
                    sb2.append(", hardwareAccelerated=");
                    sb2.append(((d5a) this.b).c.isHardwareAccelerated());
                    sb2.append(", displayRefreshRate=");
                    if (((d5a) this.b).c.getDisplay() == null) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Float.valueOf(((d5a) this.b).c.getDisplay().getRefreshRate());
                    }
                    sb2.append(valueOf);
                    g5aVar2.b(sb2.toString());
                }
                d5a d5aVar4 = (d5a) this.b;
                long j5 = d5aVar4.L0;
                if (j5 != 0) {
                    long j6 = elapsedRealtimeNanos - j5;
                    j = 0;
                    d5aVar4.N0++;
                    d5aVar4.O0 += j6;
                    j2 = 1;
                    double d = j6;
                    d5aVar4.P0 = (d * d) + d5aVar4.P0;
                    long j7 = d5aVar4.Q0;
                    if (j7 == 0 || j6 < j7) {
                        d5aVar4.Q0 = j6;
                    }
                    d5aVar4.R0 = Math.max(d5aVar4.R0, j6);
                    if (j6 > 50000000) {
                        d5aVar4.S0++;
                    }
                    if (j6 > 100000000) {
                        d5aVar4.T0++;
                    }
                } else {
                    j = 0;
                    j2 = 1;
                }
                d5a d5aVar5 = (d5a) this.b;
                d5aVar5.L0 = elapsedRealtimeNanos;
                long j8 = d5aVar5.M0;
                if (timestamp2 > j8) {
                    if (d5aVar5.V0 == j) {
                        d5aVar5.V0 = timestamp2;
                    }
                    d5aVar5.W0 = timestamp2;
                    d5aVar5.U0 += j2;
                } else if (j8 != j) {
                    d5aVar5.X0 += j2;
                }
                d5aVar5.M0 = timestamp2;
                d5aVar5.K0 += j2;
                if (elapsedRealtimeNanos - d5aVar5.J0 >= 5000000000L) {
                    p36 p36Var2 = d5aVar5.c;
                    long j9 = d5aVar5.W0 - d5aVar5.V0;
                    if (j9 > j) {
                        long j10 = d5aVar5.U0;
                        if (j10 > j2) {
                            f = (((float) (j10 - j2)) * 1.0E9f) / ((float) j9);
                            d5aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) d5aVar5.K0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + d5a.d(d5aVar5.O0, d5aVar5.N0) + ", min=" + (((float) d5aVar5.Q0) / 1000000.0f) + ", max=" + (((float) d5aVar5.R0) / 1000000.0f) + ", jitter=" + d5a.W(d5aVar5.P0, d5aVar5.O0, d5aVar5.N0) + "}, gaps={over50ms=" + d5aVar5.S0 + ", over100ms=" + d5aVar5.T0 + "}, nonMonotonicTimestamps=" + d5aVar5.X0 + ", viewState={shown=" + p36Var2.isShown() + ", alpha=" + p36Var2.getAlpha() + ", windowVisibility=" + p36Var2.getWindowVisibility() + "}");
                            d5aVar5.R();
                            d5aVar5.J0 = elapsedRealtimeNanos;
                            return;
                        }
                    }
                    f = 0.0f;
                    d5aVar5.j.b("preview frame delivery: callbackFps=" + ((((float) d5aVar5.K0) * 1.0E9f) / ((float) j3)) + ", timestampFps=" + f + ", callbackIntervalMs={avg=" + d5a.d(d5aVar5.O0, d5aVar5.N0) + ", min=" + (((float) d5aVar5.Q0) / 1000000.0f) + ", max=" + (((float) d5aVar5.R0) / 1000000.0f) + ", jitter=" + d5a.W(d5aVar5.P0, d5aVar5.O0, d5aVar5.N0) + "}, gaps={over50ms=" + d5aVar5.S0 + ", over100ms=" + d5aVar5.T0 + "}, nonMonotonicTimestamps=" + d5aVar5.X0 + ", viewState={shown=" + p36Var2.isShown() + ", alpha=" + p36Var2.getAlpha() + ", windowVisibility=" + p36Var2.getWindowVisibility() + "}");
                    d5aVar5.R();
                    d5aVar5.J0 = elapsedRealtimeNanos;
                    return;
                }
                return;
            case 3:
            case 4:
            case 5:
                return;
            default:
                kmd kmdVar = (kmd) this.b;
                if (kmdVar.r == 1) {
                    kmdVar.n.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 12));
                    kmdVar.n.invalidate();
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
