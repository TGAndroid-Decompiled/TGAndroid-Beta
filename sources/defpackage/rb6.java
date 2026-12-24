package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class rb6 extends d03 implements og3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(rb6.class, "runningWorkers$volatile");
    public static final long r = cy.a.objectFieldOffset(rb6.class.getDeclaredField("runningWorkers$volatile"));
    public final og3 c;
    public final d03 d;
    public final int e;
    public final el6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public rb6(d03 d03Var, int i) {
        og3 og3Var;
        if (d03Var instanceof og3) {
            og3Var = (og3) d03Var;
        } else {
            og3Var = null;
        }
        this.c = og3Var == null ? rd3.a : og3Var;
        this.d = d03Var;
        this.e = i;
        this.f = new el6();
        this.h = new Object();
    }

    @Override
    public final hs3 a(long j, p5c p5cVar, a03 a03Var) {
        return this.c.a(j, p5cVar, a03Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        this.c.b(j, gc1Var);
    }

    @Override
    public final void d(a03 a03Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = cy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable g = g();
                if (g != null) {
                    this.d.d(this, new y4e((Object) this, (Object) g, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable g() {
        while (true) {
            Runnable runnable = (Runnable) this.f.d();
            if (runnable == null) {
                synchronized (this.h) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.f.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }

    @Override
    public final String toString() {
        return this.d + ".limitedParallelism(" + this.e + ')';
    }
}
