package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class ga6 extends wz2 implements fg3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(ga6.class, "runningWorkers$volatile");
    public static final long r = cy.a.objectFieldOffset(ga6.class.getDeclaredField("runningWorkers$volatile"));
    public final fg3 c;
    public final wz2 d;
    public final int e;
    public final sj6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public ga6(wz2 wz2Var, int i) {
        fg3 fg3Var;
        if (wz2Var instanceof fg3) {
            fg3Var = (fg3) wz2Var;
        } else {
            fg3Var = null;
        }
        this.c = fg3Var == null ? ld3.a : fg3Var;
        this.d = wz2Var;
        this.e = i;
        this.f = new sj6();
        this.h = new Object();
    }

    @Override
    public final or3 a(long j, b1c b1cVar, tz2 tz2Var) {
        return this.c.a(j, b1cVar, tz2Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        this.c.b(j, gc1Var);
    }

    @Override
    public final void c(tz2 tz2Var, Runnable runnable) {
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
                    this.d.c(this, new qzd((Object) this, (Object) f, false, (byte) 6));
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
