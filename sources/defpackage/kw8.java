package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class kw8 extends c2 implements gg1, fca {
    public final i21 e;

    public kw8(qz2 qz2Var, i21 i21Var) {
        super(qz2Var, true);
        this.e = i21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            fne.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        mhc mhcVar = (mhc) obj;
        this.e.c(null, false);
    }

    public final void S(m43 m43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        i21 i21Var = this.e;
        i21Var.getClass();
        long j = i21.s;
        do {
            unsafe = ay.a;
            if (unsafe.compareAndSwapObject(i21Var, i21.s, (Object) null, m43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(i21Var, j) == null);
        while (true) {
            Object objectVolatile = ay.a.getObjectVolatile(i21Var, j);
            qv2 qv2Var = k21.q;
            if (objectVolatile == qv2Var) {
                qv2 qv2Var2 = k21.r;
                do {
                    unsafe2 = ay.a;
                    if (unsafe2.compareAndSwapObject(i21Var, i21.s, qv2Var, qv2Var2)) {
                        m43Var.invoke(i21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(i21Var, j) == qv2Var);
            } else if (objectVolatile == k21.r) {
                xpb.d("Another handler was already registered and successfully invoked");
                return;
            } else {
                pb5.i(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(dz2 dz2Var, Object obj) {
        return this.e.a(dz2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new u06(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(mhc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = h16.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
