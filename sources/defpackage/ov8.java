package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class ov8 extends c2 implements eg1, sba {
    public final d21 e;

    public ov8(oz2 oz2Var, d21 d21Var) {
        super(oz2Var, true);
        this.e = d21Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            ume.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        chc chcVar = (chc) obj;
        this.e.c(null, false);
    }

    public final void S(i43 i43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        d21 d21Var = this.e;
        d21Var.getClass();
        long j = d21.s;
        do {
            unsafe = wx.a;
            if (unsafe.compareAndSwapObject(d21Var, d21.s, (Object) null, i43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(d21Var, j) == null);
        while (true) {
            Object objectVolatile = wx.a.getObjectVolatile(d21Var, j);
            xu5 xu5Var = f21.q;
            if (objectVolatile == xu5Var) {
                xu5 xu5Var2 = f21.r;
                do {
                    unsafe2 = wx.a;
                    if (unsafe2.compareAndSwapObject(d21Var, d21.s, xu5Var, xu5Var2)) {
                        i43Var.invoke(d21Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(d21Var, j) == xu5Var);
            } else if (objectVolatile == f21.r) {
                fpb.c("Another handler was already registered and successfully invoked");
                return;
            } else {
                ka5.i(objectVolatile, "Another handler is already registered: ");
                return;
            }
        }
    }

    @Override
    public final Object a(bz2 bz2Var, Object obj) {
        return this.e.a(bz2Var, obj);
    }

    @Override
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new sz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(chc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = f06.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
