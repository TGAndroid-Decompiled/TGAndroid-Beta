package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class p56 extends yx2 implements ee3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(p56.class, "runningWorkers$volatile");
    public static final long r = ex.a.objectFieldOffset(p56.class.getDeclaredField("runningWorkers$volatile"));
    public final ee3 c;
    public final yx2 d;
    public final int e;
    public final af6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public p56(yx2 yx2Var, int i) {
        ee3 ee3Var;
        if (yx2Var instanceof ee3) {
            ee3Var = (ee3) yx2Var;
        } else {
            ee3Var = null;
        }
        this.c = ee3Var == null ? kb3.a : ee3Var;
        this.d = yx2Var;
        this.e = i;
        this.f = new af6();
        this.h = new Object();
    }

    @Override
    public final op3 a(long j, dvb dvbVar, vx2 vx2Var) {
        return this.c.a(j, dvbVar, vx2Var);
    }

    @Override
    public final void b(long j, xa1 xa1Var) {
        this.c.b(j, xa1Var);
    }

    @Override
    public final void c(vx2 vx2Var, Runnable runnable) {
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
                    this.d.c(this, new ftd((Object) this, (Object) f, false, (byte) 6));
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
