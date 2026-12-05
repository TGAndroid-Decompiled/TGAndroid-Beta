package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class v86 extends mz2 implements vf3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(v86.class, "runningWorkers$volatile");
    public static final long r = rx.a.objectFieldOffset(v86.class.getDeclaredField("runningWorkers$volatile"));
    public final vf3 c;
    public final mz2 d;
    public final int e;
    public final ii6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public v86(mz2 mz2Var, int i) {
        vf3 vf3Var;
        if (mz2Var instanceof vf3) {
            vf3Var = (vf3) mz2Var;
        } else {
            vf3Var = null;
        }
        this.c = vf3Var == null ? ad3.a : vf3Var;
        this.d = mz2Var;
        this.e = i;
        this.f = new ii6();
        this.h = new Object();
    }

    @Override
    public final gr3 a(long j, a0c a0cVar, jz2 jz2Var) {
        return this.c.a(j, a0cVar, jz2Var);
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
        this.c.b(j, wb1Var);
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = rx.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new syd((Object) this, (Object) f, false, (byte) 6));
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
