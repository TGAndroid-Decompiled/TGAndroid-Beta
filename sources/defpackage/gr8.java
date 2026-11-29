package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class gr8 extends c2 implements xf1, g7a {
    public final z11 e;

    public gr8(sy2 sy2Var, z11 z11Var) {
        super(sy2Var, true);
        this.e = z11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            hhe.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        icc iccVar = (icc) obj;
        this.e.c(null, false);
    }

    public final void S(m33 m33Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        z11 z11Var = this.e;
        z11Var.getClass();
        long j = z11.s;
        do {
            unsafe = fy.a;
            if (unsafe.compareAndSwapObject(z11Var, z11.s, (Object) null, m33Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(z11Var, j) == null);
        while (true) {
            Object objectVolatile = fy.a.getObjectVolatile(z11Var, j);
            ky5 ky5Var = b21.q;
            if (objectVolatile == ky5Var) {
                ky5 ky5Var2 = b21.r;
                do {
                    unsafe2 = fy.a;
                    if (unsafe2.compareAndSwapObject(z11Var, z11.s, ky5Var, ky5Var2)) {
                        m33Var.invoke(z11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(z11Var, j) == ky5Var);
            } else if (objectVolatile == b21.r) {
                okb.g("Another handler was already registered and successfully invoked");
                return;
            } else {
                no5.h(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(fy2 fy2Var, Object obj) {
        return this.e.a(fy2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new bx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(icc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = ox5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
