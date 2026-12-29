package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class lb6 extends mz2 implements hh3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(lb6.class, "runningWorkers$volatile");
    public static final long r = ny.a.objectFieldOffset(lb6.class.getDeclaredField("runningWorkers$volatile"));
    public final hh3 c;
    public final mz2 d;
    public final int e;
    public final nl6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public lb6(mz2 mz2Var, int i) {
        hh3 hh3Var;
        if (mz2Var instanceof hh3) {
            hh3Var = (hh3) mz2Var;
        } else {
            hh3Var = null;
        }
        this.c = hh3Var == null ? rd3.a : hh3Var;
        this.d = mz2Var;
        this.e = i;
        this.f = new nl6();
        this.h = new Object();
    }

    @Override
    public final us3 a(long j, uqe uqeVar, jz2 jz2Var) {
        return this.c.a(j, uqeVar, jz2Var);
    }

    @Override
    public final void b(long j, mc1 mc1Var) {
        this.c.b(j, mc1Var);
    }

    @Override
    public final void d(jz2 jz2Var, Runnable runnable) {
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
                    this.d.d(this, new trg(this, i, false, (byte) 6));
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
