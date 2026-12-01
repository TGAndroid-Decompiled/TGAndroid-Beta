package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class q76 extends ty2 implements cf3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(q76.class, "runningWorkers$volatile");
    public static final long r = dx.a.objectFieldOffset(q76.class.getDeclaredField("runningWorkers$volatile"));
    public final cf3 c;
    public final ty2 d;
    public final int e;
    public final dh6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public q76(ty2 ty2Var, int i) {
        cf3 cf3Var;
        if (ty2Var instanceof cf3) {
            cf3Var = (cf3) ty2Var;
        } else {
            cf3Var = null;
        }
        this.c = cf3Var == null ? hc3.a : cf3Var;
        this.d = ty2Var;
        this.e = i;
        this.f = new dh6();
        this.h = new Object();
    }

    @Override
    public final lq3 a(long j, qxb qxbVar, qy2 qy2Var) {
        return this.c.a(j, qxbVar, qy2Var);
    }

    @Override
    public final void b(long j, jb1 jb1Var) {
        this.c.b(j, jb1Var);
    }

    @Override
    public final void c(qy2 qy2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = dx.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new dwd((Object) this, (Object) f, false, (byte) 6));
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
