package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class k66 extends vy2 implements ff3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(k66.class, "runningWorkers$volatile");
    public static final long r = fy.a.objectFieldOffset(k66.class.getDeclaredField("runningWorkers$volatile"));
    public final ff3 c;
    public final vy2 d;
    public final int e;
    public final vf6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public k66(vy2 vy2Var, int i) {
        ff3 ff3Var;
        if (vy2Var instanceof ff3) {
            ff3Var = (ff3) vy2Var;
        } else {
            ff3Var = null;
        }
        this.c = ff3Var == null ? jc3.a : ff3Var;
        this.d = vy2Var;
        this.e = i;
        this.f = new vf6();
        this.h = new Object();
    }

    @Override
    public final lq3 a(long j, pvb pvbVar, sy2 sy2Var) {
        return this.c.a(j, pvbVar, sy2Var);
    }

    @Override
    public final void b(long j, xb1 xb1Var) {
        this.c.b(j, xb1Var);
    }

    @Override
    public final void c(sy2 sy2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = fy.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new ttd((Object) this, (Object) f, false, (byte) 6));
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
