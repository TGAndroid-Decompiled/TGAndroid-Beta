package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class vg3 implements oef {
    public final boolean a;
    public final kf4 b;
    public final ScheduledExecutorService c;
    public final oi d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public vg3(boolean z, kf4 kf4Var, ScheduledExecutorService scheduledExecutorService, oi oiVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = kf4Var;
        this.c = scheduledExecutorService;
        this.d = oiVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final qef a(Context context, xn2 xn2Var, boolean z, ui2 ui2Var) {
        return c(context, xn2Var, z, cs3.a, ui2Var);
    }

    public final DefaultVideoFrameProcessor$Factory$Builder b() {
        ?? obj = new Object();
        obj.a = this.c;
        obj.b = this.b;
        obj.c = this.d;
        obj.d = this.e;
        obj.e = this.f;
        obj.f = !this.a;
        obj.g = this.g;
        obj.h = this.h;
        return obj;
    }

    public final xg3 c(final Context context, final xn2 xn2Var, final boolean z, final Executor executor, final pef pefVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = lbf.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new ot2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final mef mefVar = new mef(scheduledExecutorService, z2, new pg3(pefVar, (byte) 1));
        g55 g55Var = this.b;
        if (g55Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (g55Var == null) {
            g55Var = new c57((byte) 24);
        }
        final g55 g55Var2 = g55Var;
        try {
            return (xg3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    yk9 yk9Var;
                    g55 g55Var3 = g55Var2;
                    vg3 vg3Var = vg3.this;
                    boolean z4 = vg3Var.f;
                    oi oiVar = vg3Var.d;
                    byte b = vg3Var.e;
                    boolean z5 = vg3Var.a;
                    boolean z6 = vg3Var.g;
                    boolean z7 = vg3Var.h;
                    int i = xg3.z;
                    EGLDisplay p = agg.p();
                    xn2 xn2Var2 = xn2Var;
                    boolean h = xn2.h(xn2Var2);
                    if (h) {
                        iArr = agg.b;
                    } else {
                        iArr = agg.a;
                    }
                    try {
                        EGLContext d = g55Var3.d(p, 3, iArr);
                        create = Pair.create(d, g55Var3.o(d, p));
                    } catch (p55 unused) {
                        EGLContext d2 = g55Var3.d(p, 2, iArr);
                        create = Pair.create(d2, g55Var3.o(d2, p));
                    }
                    wn2 a = xn2Var2.a();
                    a.c = 1;
                    a.e = null;
                    xn2 a2 = a.a();
                    if (!h) {
                        a2 = xn2Var2;
                    }
                    pef pefVar2 = pefVar;
                    pg3 pg3Var = new pg3(pefVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    mef mefVar2 = mefVar;
                    Executor executor2 = executor;
                    xd1 xd1Var = new xd1(context2, a2, g55Var3, mefVar2, executor2, pg3Var, z5, z6, z7);
                    boolean z8 = z;
                    qm4 qm4Var = new qm4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, xn2Var2, mefVar2, executor2, pefVar2, oiVar, b, z8);
                    if (z4) {
                        yk9Var = new yk9(context2, h);
                    } else {
                        yk9Var = null;
                    }
                    return new xg3(context2, g55Var3, z3, p, xd1Var, mefVar2, pefVar2, executor2, qm4Var, z8, xn2Var2, yk9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new hef(e);
        } catch (ExecutionException e2) {
            throw new hef(e2);
        }
    }
}
