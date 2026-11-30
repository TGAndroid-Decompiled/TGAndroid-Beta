package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class t66 extends ay2 implements he3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(t66.class, "runningWorkers$volatile");
    public static final long r = ex.a.objectFieldOffset(t66.class.getDeclaredField("runningWorkers$volatile"));
    public final he3 c;
    public final ay2 d;
    public final int e;
    public final fg6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public t66(ay2 ay2Var, int i) {
        he3 he3Var;
        if (ay2Var instanceof he3) {
            he3Var = (he3) ay2Var;
        } else {
            he3Var = null;
        }
        this.c = he3Var == null ? nb3.a : he3Var;
        this.d = ay2Var;
        this.e = i;
        this.f = new fg6();
        this.h = new Object();
    }

    @Override
    public final rp3 a(long j, kwb kwbVar, xx2 xx2Var) {
        return this.c.a(j, kwbVar, xx2Var);
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        this.c.b(j, xa1Var);
    }

    @Override
    public final void c(xx2 xx2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ex.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new avd((Object) this, (Object) f, false, (byte) 6));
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
