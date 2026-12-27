package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class lh6 extends f23 implements bk3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(lh6.class, "runningWorkers$volatile");
    public static final long r = cz.a.objectFieldOffset(lh6.class.getDeclaredField("runningWorkers$volatile"));
    public final bk3 c;
    public final f23 d;
    public final int e;
    public final zq6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public lh6(f23 f23Var, int i) {
        bk3 bk3Var;
        if (f23Var instanceof bk3) {
            bk3Var = (bk3) f23Var;
        } else {
            bk3Var = null;
        }
        this.c = bk3Var == null ? ng3.a : bk3Var;
        this.d = f23Var;
        this.e = i;
        this.f = new zq6();
        this.h = new Object();
    }

    @Override
    public final uv3 a(long j, rwd rwdVar, c23 c23Var) {
        return this.c.a(j, rwdVar, c23Var);
    }

    @Override
    public final void b(long j, td1 td1Var) {
        this.c.b(j, td1Var);
    }

    @Override
    public final void d(c23 c23Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = cz.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable i = i();
                if (i != null) {
                    this.d.d(this, new sxf(this, i, false, (byte) 6));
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
