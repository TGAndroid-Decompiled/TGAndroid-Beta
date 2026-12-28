package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class hb6 extends kz2 implements gh3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(hb6.class, "runningWorkers$volatile");
    public static final long r = ny.a.objectFieldOffset(hb6.class.getDeclaredField("runningWorkers$volatile"));
    public final gh3 c;
    public final kz2 d;
    public final int e;
    public final sk6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public hb6(kz2 kz2Var, int i) {
        gh3 gh3Var;
        if (kz2Var instanceof gh3) {
            gh3Var = (gh3) kz2Var;
        } else {
            gh3Var = null;
        }
        this.c = gh3Var == null ? qd3.a : gh3Var;
        this.d = kz2Var;
        this.e = i;
        this.f = new sk6();
        this.h = new Object();
    }

    @Override
    public final ts3 a(long j, tne tneVar, hz2 hz2Var) {
        return this.c.a(j, tneVar, hz2Var);
    }

    @Override
    public final void b(long j, lc1 lc1Var) {
        this.c.b(j, lc1Var);
    }

    @Override
    public final void d(hz2 hz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ny.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new zng(this, i, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable i() {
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
