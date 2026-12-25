package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class qh6 extends l23 implements ik3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(qh6.class, "runningWorkers$volatile");
    public static final long r = ez.a.objectFieldOffset(qh6.class.getDeclaredField("runningWorkers$volatile"));
    public final ik3 c;
    public final l23 d;
    public final int e;
    public final dr6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public qh6(l23 l23Var, int i) {
        ik3 ik3Var;
        if (l23Var instanceof ik3) {
            ik3Var = (ik3) l23Var;
        } else {
            ik3Var = null;
        }
        this.c = ik3Var == null ? tg3.a : ik3Var;
        this.d = l23Var;
        this.e = i;
        this.f = new dr6();
        this.h = new Object();
    }

    @Override
    public final yv3 a(long j, dcc dccVar, i23 i23Var) {
        return this.c.a(j, dccVar, i23Var);
    }

    @Override
    public final void b(long j, xd1 xd1Var) {
        this.c.b(j, xd1Var);
    }

    @Override
    public final void d(i23 i23Var, Runnable runnable) {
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
                    this.d.d(this, new dde(this, i, false, (byte) 6));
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
