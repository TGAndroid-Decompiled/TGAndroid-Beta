package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class tw8 extends c2 implements ig1, mca {
    public final i21 e;

    public tw8(tz2 tz2Var, i21 i21Var) {
        super(tz2Var, true);
        this.e = i21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            nne.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        whc whcVar = (whc) obj;
        this.e.c(null, false);
    }

    public final void S(o43 o43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i21 i21Var = this.e;
        i21Var.getClass();
        long j = i21.s;
        do {
            unsafe = cy.a;
            if (unsafe.compareAndSwapObject(i21Var, i21.s, (Object) null, o43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(i21Var, j) == null);
        while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(i21Var, j);
            sv2 sv2Var = k21.q;
            if (objectVolatile == sv2Var) {
                sv2 sv2Var2 = k21.r;
                do {
                    unsafe2 = cy.a;
                    if (unsafe2.compareAndSwapObject(i21Var, i21.s, sv2Var, sv2Var2)) {
                        o43Var.invoke(i21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(i21Var, j) == sv2Var);
            } else if (objectVolatile == k21.r) {
                bqb.d("Another handler was already registered and successfully invoked");
                return;
            } else {
                pb5.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(gz2 gz2Var, Object obj) {
        return this.e.a(gz2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new w06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(whc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = j16.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
