package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class a86 extends xx2 implements qf3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(a86.class, "runningWorkers$volatile");
    public static final long r = jy.a.objectFieldOffset(a86.class.getDeclaredField("runningWorkers$volatile"));
    public final qf3 c;
    public final xx2 d;
    public final int e;
    public final wh6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public a86(xx2 xx2Var, int i) {
        qf3 qf3Var;
        if (xx2Var instanceof qf3) {
            qf3Var = (qf3) xx2Var;
        } else {
            qf3Var = null;
        }
        this.c = qf3Var == null ? cc3.a : qf3Var;
        this.d = xx2Var;
        this.e = i;
        this.f = new wh6();
        this.h = new Object();
    }

    @Override
    public final er3 a(long j, rze rzeVar, ux2 ux2Var) {
        return this.c.a(j, rzeVar, ux2Var);
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
        this.c.b(j, xb1Var);
    }

    @Override
    public final void d(ux2 ux2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = jy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new hzg(this, i, false, (byte) 6));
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
