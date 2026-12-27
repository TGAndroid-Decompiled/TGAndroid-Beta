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
public final class pj3 implements hke {
    public final boolean a;
    public final us4 b;
    public final ScheduledExecutorService c;
    public final qi d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public pj3(boolean z, us4 us4Var, ScheduledExecutorService scheduledExecutorService, qi qiVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = us4Var;
        this.c = scheduledExecutorService;
        this.d = qiVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final jke a(Context context, lq2 lq2Var, boolean z, gl2 gl2Var) {
        return c(context, lq2Var, z, cv3.a, gl2Var);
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

    public final rj3 c(final Context context, final lq2 lq2Var, final boolean z, final Executor executor, final ike ikeVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = ghe.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new cw2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final fke fkeVar = new fke(scheduledExecutorService, z2, new jj3(ikeVar, (byte) 1));
        h95 h95Var = this.b;
        if (h95Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (h95Var == null) {
            h95Var = new sl2((byte) 22);
        }
        final h95 h95Var2 = h95Var;
        try {
            return (rj3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    ks9 ks9Var;
                    h95 h95Var3 = h95Var2;
                    pj3 pj3Var = pj3.this;
                    boolean z4 = pj3Var.f;
                    qi qiVar = pj3Var.d;
                    byte b = pj3Var.e;
                    boolean z5 = pj3Var.a;
                    boolean z6 = pj3Var.g;
                    boolean z7 = pj3Var.h;
                    int i = rj3.z;
                    EGLDisplay p = ylf.p();
                    lq2 lq2Var2 = lq2Var;
                    boolean h = lq2.h(lq2Var2);
                    if (h) {
                        iArr = ylf.b;
                    } else {
                        iArr = ylf.a;
                    }
                    try {
                        EGLContext b2 = h95Var3.b(p, 3, iArr);
                        create = Pair.create(b2, h95Var3.F(b2, p));
                    } catch (q95 unused) {
                        EGLContext b3 = h95Var3.b(p, 2, iArr);
                        create = Pair.create(b3, h95Var3.F(b3, p));
                    }
                    kq2 a = lq2Var2.a();
                    a.c = 1;
                    a.e = null;
                    lq2 a2 = a.a();
                    if (!h) {
                        a2 = lq2Var2;
                    }
                    ike ikeVar2 = ikeVar;
                    jj3 jj3Var = new jj3(ikeVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    fke fkeVar2 = fkeVar;
                    Executor executor2 = executor;
                    s26 s26Var = new s26(context2, a2, h95Var3, fkeVar2, executor2, jj3Var, z5, z6, z7);
                    boolean z8 = z;
                    jq4 jq4Var = new jq4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, lq2Var2, fkeVar2, executor2, ikeVar2, qiVar, b, z8);
                    if (z4) {
                        ks9Var = new ks9(context2, h);
                    } else {
                        ks9Var = null;
                    }
                    return new rj3(context2, h95Var3, z3, p, s26Var, fkeVar2, ikeVar2, executor2, jq4Var, z8, lq2Var2, ks9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ake(e);
        } catch (ExecutionException e2) {
            throw new ake(e2);
        }
    }
}
