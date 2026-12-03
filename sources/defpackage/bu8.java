package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class bu8 extends c2 implements zf1, z9a {
    public final y11 e;

    public bu8(kz2 kz2Var, y11 y11Var) {
        super(kz2Var, true);
        this.e = y11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            zke.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        gfc gfcVar = (gfc) obj;
        this.e.c(null, false);
    }

    public final void S(e43 e43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        y11 y11Var = this.e;
        y11Var.getClass();
        long j = y11.s;
        do {
            unsafe = rx.a;
            if (unsafe.compareAndSwapObject(y11Var, y11.s, (Object) null, e43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(y11Var, j) == null);
        while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(y11Var, j);
            ju5 ju5Var = a21.q;
            if (objectVolatile == ju5Var) {
                ju5 ju5Var2 = a21.r;
                do {
                    unsafe2 = rx.a;
                    if (unsafe2.compareAndSwapObject(y11Var, y11.s, ju5Var, ju5Var2)) {
                        e43Var.invoke(y11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(y11Var, j) == ju5Var);
            } else if (objectVolatile == a21.r) {
                knb.g("Another handler was already registered and successfully invoked");
                return;
            } else {
                w95.i(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(xy2 xy2Var, Object obj) {
        return this.e.a(xy2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new dz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(gfc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = qz5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
