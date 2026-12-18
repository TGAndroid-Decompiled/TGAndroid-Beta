package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class jg6 extends l13 implements fj3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(jg6.class, "runningWorkers$volatile");
    public static final long r = ey.a.objectFieldOffset(jg6.class.getDeclaredField("runningWorkers$volatile"));
    public final fj3 c;
    public final l13 d;
    public final int e;
    public final xp6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public jg6(l13 l13Var, int i) {
        fj3 fj3Var;
        if (l13Var instanceof fj3) {
            fj3Var = (fj3) l13Var;
        } else {
            fj3Var = null;
        }
        this.c = fj3Var == null ? rf3.a : fj3Var;
        this.d = l13Var;
        this.e = i;
        this.f = new xp6();
        this.h = new Object();
    }

    @Override
    public final tu3 a(long j, ibc ibcVar, i13 i13Var) {
        return this.c.a(j, ibcVar, i13Var);
    }

    @Override
    public final void b(long j, ad1 ad1Var) {
        this.c.b(j, ad1Var);
    }

    @Override
    public final void c(i13 i13Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = ey.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable h = h();
                if (h != null) {
                    this.d.c(this, new vbe(this, h, false, (byte) 6));
                }
            }
        }
    }

    public final Runnable h() {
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
