package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class ea6 extends tz2 implements eg3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(ea6.class, "runningWorkers$volatile");
    public static final long r = ay.a.objectFieldOffset(ea6.class.getDeclaredField("runningWorkers$volatile"));
    public final eg3 c;
    public final tz2 d;
    public final int e;
    public final rj6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public ea6(tz2 tz2Var, int i) {
        eg3 eg3Var;
        if (tz2Var instanceof eg3) {
            eg3Var = (eg3) tz2Var;
        } else {
            eg3Var = null;
        }
        this.c = eg3Var == null ? jd3.a : eg3Var;
        this.d = tz2Var;
        this.e = i;
        this.f = new rj6();
        this.h = new Object();
    }

    @Override
    public final nr3 a(long j, w0c w0cVar, qz2 qz2Var) {
        return this.c.a(j, w0cVar, qz2Var);
    }

    @Override
    public final void b(long j, gc1 gc1Var) {
        this.c.b(j, gc1Var);
    }

    @Override
    public final void c(qz2 qz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ay.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new jzd((Object) this, (Object) f, false, (byte) 6));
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
