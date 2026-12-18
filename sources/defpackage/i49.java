package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class i49 extends b2 implements eh1, kla {
    public final a31 e;

    public i49(i13 i13Var, a31 a31Var) {
        super(i13Var, true);
        this.e = a31Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            c1f.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        fsc fscVar = (fsc) obj;
        this.e.c(null, false);
    }

    public final void S(d63 d63Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        a31 a31Var = this.e;
        a31Var.getClass();
        long j = a31.s;
        do {
            unsafe = ey.a;
            if (unsafe.compareAndSwapObject(a31Var, a31.s, (Object) null, d63Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(a31Var, j) == null);
        while (true) {
            Object objectVolatile = ey.a.getObjectVolatile(a31Var, j);
            cv3 cv3Var = c31.q;
            if (objectVolatile == cv3Var) {
                cv3 cv3Var2 = c31.r;
                do {
                    unsafe2 = ey.a;
                    if (unsafe2.compareAndSwapObject(a31Var, a31.s, cv3Var, cv3Var2)) {
                        d63Var.invoke(a31Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(a31Var, j) == cv3Var);
            } else if (objectVolatile == c31.r) {
                wzb.b("Another handler was already registered and successfully invoked");
                return;
            } else {
                wd5.j(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(v03 v03Var, Object obj) {
        return this.e.a(v03Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new a76(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(fsc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = n76.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
