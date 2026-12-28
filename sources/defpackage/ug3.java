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
public final class ug3 implements saf {
    public final boolean a;
    public final jf4 b;
    public final ScheduledExecutorService c;
    public final oi d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ug3(boolean z, jf4 jf4Var, ScheduledExecutorService scheduledExecutorService, oi oiVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = jf4Var;
        this.c = scheduledExecutorService;
        this.d = oiVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final uaf a(Context context, wn2 wn2Var, boolean z, ti2 ti2Var) {
        return c(context, wn2Var, z, bs3.a, ti2Var);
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

    public final wg3 c(final Context context, final wn2 wn2Var, final boolean z, final Executor executor, final taf tafVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = t7f.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new nt2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final qaf qafVar = new qaf(scheduledExecutorService, z2, new og3(tafVar, (byte) 1));
        f55 f55Var = this.b;
        if (f55Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (f55Var == null) {
            f55Var = new v37((byte) 24);
        }
        final f55 f55Var2 = f55Var;
        try {
            return (wg3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    gj9 gj9Var;
                    f55 f55Var3 = f55Var2;
                    ug3 ug3Var = ug3.this;
                    boolean z4 = ug3Var.f;
                    oi oiVar = ug3Var.d;
                    byte b = ug3Var.e;
                    boolean z5 = ug3Var.a;
                    boolean z6 = ug3Var.g;
                    boolean z7 = ug3Var.h;
                    int i = wg3.z;
                    EGLDisplay p = ncg.p();
                    wn2 wn2Var2 = wn2Var;
                    boolean h = wn2.h(wn2Var2);
                    if (h) {
                        iArr = ncg.b;
                    } else {
                        iArr = ncg.a;
                    }
                    try {
                        EGLContext d = f55Var3.d(p, 3, iArr);
                        create = Pair.create(d, f55Var3.o(d, p));
                    } catch (o55 unused) {
                        EGLContext d2 = f55Var3.d(p, 2, iArr);
                        create = Pair.create(d2, f55Var3.o(d2, p));
                    }
                    vn2 a = wn2Var2.a();
                    a.c = 1;
                    a.e = null;
                    wn2 a2 = a.a();
                    if (!h) {
                        a2 = wn2Var2;
                    }
                    taf tafVar2 = tafVar;
                    og3 og3Var = new og3(tafVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    qaf qafVar2 = qafVar;
                    Executor executor2 = executor;
                    cx5 cx5Var = new cx5(context2, a2, f55Var3, qafVar2, executor2, og3Var, z5, z6, z7);
                    boolean z8 = z;
                    pm4 pm4Var = new pm4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, wn2Var2, qafVar2, executor2, tafVar2, oiVar, b, z8);
                    if (z4) {
                        gj9Var = new gj9(context2, h);
                    } else {
                        gj9Var = null;
                    }
                    return new wg3(context2, f55Var3, z3, p, cx5Var, qafVar2, tafVar2, executor2, pm4Var, z8, wn2Var2, gj9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new laf(e);
        } catch (ExecutionException e2) {
            throw new laf(e2);
        }
    }
}
