package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class sh6 extends n23 implements kk3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(sh6.class, "runningWorkers$volatile");
    public static final long r = ez.a.objectFieldOffset(sh6.class.getDeclaredField("runningWorkers$volatile"));
    public final kk3 c;
    public final n23 d;
    public final int e;
    public final gr6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public sh6(n23 n23Var, int i) {
        kk3 kk3Var;
        if (n23Var instanceof kk3) {
            kk3Var = (kk3) n23Var;
        } else {
            kk3Var = null;
        }
        this.c = kk3Var == null ? vg3.a : kk3Var;
        this.d = n23Var;
        this.e = i;
        this.f = new gr6();
        this.h = new Object();
    }

    @Override
    public final aw3 a(long j, ndc ndcVar, k23 k23Var) {
        return this.c.a(j, ndcVar, k23Var);
    }

    @Override
    public final void b(long j, zd1 zd1Var) {
        this.c.b(j, zd1Var);
    }

    @Override
    public final void d(k23 k23Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ez.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new mee(this, i, false, (byte) 6));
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
