package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class s59 extends b2 implements wh1, tma {
    public final u31 e;

    public s59(c23 c23Var, u31 u31Var) {
        super(c23Var, true);
        this.e = u31Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            bng.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        rde rdeVar = (rde) obj;
        this.e.c(null, false);
    }

    public final void S(z63 z63Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        u31 u31Var = this.e;
        u31Var.getClass();
        long j = u31.s;
        do {
            unsafe = cz.a;
            if (unsafe.compareAndSwapObject(u31Var, u31.s, (Object) null, z63Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(u31Var, j) == null);
        while (true) {
            Object objectVolatile = cz.a.getObjectVolatile(u31Var, j);
            dy2 dy2Var = w31.q;
            if (objectVolatile == dy2Var) {
                dy2 dy2Var2 = w31.r;
                do {
                    unsafe2 = cz.a;
                    if (unsafe2.compareAndSwapObject(u31Var, u31.s, dy2Var, dy2Var2)) {
                        z63Var.invoke(u31Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(u31Var, j) == dy2Var);
            } else if (objectVolatile == w31.r) {
                dld.b("Another handler was already registered and successfully invoked");
                return;
            } else {
                ye5.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(p13 p13Var, Object obj) {
        return this.e.a(p13Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new a86(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(rde.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = n86.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
