package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class hs8 extends c2 implements ze1, g8a {
    public final a11 e;

    public hs8(xx2 xx2Var, a11 a11Var) {
        super(xx2Var, true);
        this.e = a11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            tie.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        edc edcVar = (edc) obj;
        this.e.c(null, false);
    }

    public final void S(q23 q23Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        a11 a11Var = this.e;
        a11Var.getClass();
        long j = a11.s;
        do {
            unsafe = ex.a;
            if (unsafe.compareAndSwapObject(a11Var, a11.s, (Object) null, q23Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(a11Var, j) == null);
        while (true) {
            Object objectVolatile = ex.a.getObjectVolatile(a11Var, j);
            sy5 sy5Var = c11.q;
            if (objectVolatile == sy5Var) {
                sy5 sy5Var2 = c11.r;
                do {
                    unsafe2 = ex.a;
                    if (unsafe2.compareAndSwapObject(a11Var, a11.s, sy5Var, sy5Var2)) {
                        q23Var.invoke(a11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(a11Var, j) == sy5Var);
            } else if (objectVolatile == c11.r) {
                llb.g("Another handler was already registered and successfully invoked");
                return;
            } else {
                d85.h(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(kx2 kx2Var, Object obj) {
        return this.e.a(kx2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new jx5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(edc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = wx5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
