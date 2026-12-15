package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ox8 extends c2 implements kg1, nda {
    public final i21 e;

    public ox8(d03 d03Var, i21 i21Var) {
        super(d03Var, true);
        this.e = i21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            spe.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        ojc ojcVar = (ojc) obj;
        this.e.c(null, false);
    }

    public final void S(z43 z43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i21 i21Var = this.e;
        i21Var.getClass();
        long j = i21.s;
        do {
            unsafe = cy.a;
            if (unsafe.compareAndSwapObject(i21Var, i21.s, (Object) null, z43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(i21Var, j) == null);
        while (true) {
            Object objectVolatile = cy.a.getObjectVolatile(i21Var, j);
            zk9 zk9Var = k21.q;
            if (objectVolatile == zk9Var) {
                zk9 zk9Var2 = k21.r;
                do {
                    unsafe2 = cy.a;
                    if (unsafe2.compareAndSwapObject(i21Var, i21.s, zk9Var, zk9Var2)) {
                        z43Var.invoke(i21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(i21Var, j) == zk9Var);
            } else if (objectVolatile == k21.r) {
                trb.b("Another handler was already registered and successfully invoked");
                return;
            } else {
                h95.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(qz2 qz2Var, Object obj) {
        return this.e.a(qz2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new t16(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(ojc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = g26.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
