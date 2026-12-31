package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class vt8 extends b2 implements ag1, j8a {
    public final h21 e;

    public vt8(ux2 ux2Var, h21 h21Var) {
        super(ux2Var, true);
        this.e = h21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            wqh.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        fgf fgfVar = (fgf) obj;
        this.e.c(null, false);
    }

    public final void S(o23 o23Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        h21 h21Var = this.e;
        h21Var.getClass();
        long j = h21.s;
        do {
            unsafe = jy.a;
            if (unsafe.compareAndSwapObject(h21Var, h21.s, (Object) null, o23Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(h21Var, j) == null);
        while (true) {
            Object objectVolatile = jy.a.getObjectVolatile(h21Var, j);
            xt2 xt2Var = j21.q;
            if (objectVolatile == xt2Var) {
                xt2 xt2Var2 = j21.r;
                do {
                    unsafe2 = jy.a;
                    if (unsafe2.compareAndSwapObject(h21Var, h21.s, xt2Var, xt2Var2)) {
                        o23Var.invoke(h21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(h21Var, j) == xt2Var);
            } else if (objectVolatile == j21.r) {
                une.b("Another handler was already registered and successfully invoked");
                return;
            } else {
                c85.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(hx2 hx2Var, Object obj) {
        return this.e.a(hx2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new yy5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(fgf.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = lz5.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
