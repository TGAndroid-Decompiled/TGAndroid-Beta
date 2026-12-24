package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class fz8 extends c2 implements hg1, lfa {
    public final f21 e;

    public fz8(a03 a03Var, f21 f21Var) {
        super(a03Var, true);
        this.e = f21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            pse.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        emc emcVar = (emc) obj;
        this.e.c(null, false);
    }

    public final void S(v43 v43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        f21 f21Var = this.e;
        f21Var.getClass();
        long j = f21.s;
        do {
            unsafe = cy.a;
            if (unsafe.compareAndSwapObject(f21Var, f21.s, (Object) null, v43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(f21Var, j) == null);
        while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(f21Var, j);
            kf3 kf3Var = h21.q;
            if (objectVolatile == kf3Var) {
                kf3 kf3Var2 = h21.r;
                do {
                    unsafe2 = cy.a;
                    if (unsafe2.compareAndSwapObject(f21Var, f21.s, kf3Var, kf3Var2)) {
                        v43Var.invoke(f21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(f21Var, j) == kf3Var);
            } else if (objectVolatile == h21.r) {
                cub.b("Another handler was already registered and successfully invoked");
                return;
            } else {
                ad5.i(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(nz2 nz2Var, Object obj) {
        return this.e.a(nz2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new g26(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(emc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = t26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
