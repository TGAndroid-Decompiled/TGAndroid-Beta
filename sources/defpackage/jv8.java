package defpackage;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;
public final class jv8 extends c2 implements yf1, hba {
    public final y11 e;

    public jv8(jz2 jz2Var, y11 y11Var) {
        super(jz2Var, true);
        this.e = y11Var;
    }

    @Override
    public final void P(Throwable th, boolean z) {
        if (!this.e.c(th, false) && !z) {
            ome.a(this.d, th);
        }
    }

    @Override
    public final void Q(Object obj) {
        vgc vgcVar = (vgc) obj;
        this.e.c(null, false);
    }

    public final void S(d43 d43Var) {
        Unsafe unsafe;
        Unsafe unsafe2;
        y11 y11Var = this.e;
        y11Var.getClass();
        long j = y11.s;
        do {
            unsafe = rx.a;
            if (unsafe.compareAndSwapObject(y11Var, y11.s, (Object) null, d43Var)) {
                return;
            }
        } while (unsafe.getObjectVolatile(y11Var, j) == null);
        while (true) {
            Object objectVolatile = rx.a.getObjectVolatile(y11Var, j);
            ct8 ct8Var = a21.q;
            if (objectVolatile == ct8Var) {
                ct8 ct8Var2 = a21.r;
                do {
                    unsafe2 = rx.a;
                    if (unsafe2.compareAndSwapObject(y11Var, y11.s, ct8Var, ct8Var2)) {
                        d43Var.invoke(y11Var.k());
                        return;
                    }
                } while (unsafe2.getObjectVolatile(y11Var, j) == ct8Var);
            } else if (objectVolatile == a21.r) {
                xob.c("Another handler was already registered and successfully invoked");
                return;
            } else {
                ea5.i(objectVolatile, "Another handler is already registered: ");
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
            cancellationException = new nz5(l(), null, this);
        }
        j(cancellationException);
    }

    @Override
    public final Object d(Object obj) {
        return this.e.d(vgc.a);
    }

    @Override
    public final void j(CancellationException cancellationException) {
        CancellationException M = a06.M(this, cancellationException);
        this.e.c(M, true);
        i(M);
    }
}
