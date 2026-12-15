package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class fb6 extends g03 implements rg3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(fb6.class, "runningWorkers$volatile");
    public static final long r = cy.a.objectFieldOffset(fb6.class.getDeclaredField("runningWorkers$volatile"));
    public final rg3 c;
    public final g03 d;
    public final int e;
    public final sk6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public fb6(g03 g03Var, int i) {
        rg3 rg3Var;
        if (g03Var instanceof rg3) {
            rg3Var = (rg3) g03Var;
        } else {
            rg3Var = null;
        }
        this.c = rg3Var == null ? xd3.a : rg3Var;
        this.d = g03Var;
        this.e = i;
        this.f = new sk6();
        this.h = new Object();
    }

    @Override
    public final es3 a(long j, z2c z2cVar, d03 d03Var) {
        return this.c.a(j, z2cVar, d03Var);
    }

    @Override
    public final void b(long j, jc1 jc1Var) {
        this.c.b(j, jc1Var);
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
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
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new p1e((Object) this, (Object) f, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable f() {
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
