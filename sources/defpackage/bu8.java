package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class bu8 extends c2 implements yf1, z9a {
    public final x11 e;

    public bu8(jz2 jz2Var, x11 x11Var) {
        super(jz2Var, true);
        this.e = x11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            ale.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        gfc gfcVar = (gfc) obj;
        this.e.c(null, false);
    }

    public final void S(d43 d43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        x11 x11Var = this.e;
        x11Var.getClass();
        long j = x11.s;
        do {
            unsafe = qx.a;
            if (unsafe.compareAndSwapObject(x11Var, x11.s, (Object) null, d43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(x11Var, j) == null);
        while (true) {
            Object objectVolatile = qx.a.getObjectVolatile(x11Var, j);
            iu5 iu5Var = z11.q;
            if (objectVolatile == iu5Var) {
                iu5 iu5Var2 = z11.r;
                do {
                    unsafe2 = qx.a;
                    if (unsafe2.compareAndSwapObject(x11Var, x11.s, iu5Var, iu5Var2)) {
                        d43Var.invoke(x11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(x11Var, j) == iu5Var);
            } else if (objectVolatile == z11.r) {
                knb.g("Another handler was already registered and successfully invoked");
                return;
            } else {
                v95.h(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(wy2 wy2Var, Object obj) {
        return this.e.a(wy2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new cz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(gfc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = pz5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
