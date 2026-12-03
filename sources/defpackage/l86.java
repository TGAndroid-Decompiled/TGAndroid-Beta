package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class l86 extends nz2 implements wf3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(l86.class, "runningWorkers$volatile");
    public static final long r = rx.a.objectFieldOffset(l86.class.getDeclaredField("runningWorkers$volatile"));
    public final wf3 c;
    public final nz2 d;
    public final int e;
    public final yh6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public l86(nz2 nz2Var, int i) {
        wf3 wf3Var;
        if (nz2Var instanceof wf3) {
            wf3Var = (wf3) nz2Var;
        } else {
            wf3Var = null;
        }
        this.c = wf3Var == null ? bd3.a : wf3Var;
        this.d = nz2Var;
        this.e = i;
        this.f = new yh6();
        this.h = new Object();
    }

    @Override
    public final gr3 a(long j, kyb kybVar, kz2 kz2Var) {
        return this.c.a(j, kybVar, kz2Var);
    }

    @Override
    public final void b(long j, wb1 wb1Var) {
        this.c.b(j, wb1Var);
    }

    @Override
    public final void c(kz2 kz2Var, Runnable runnable) {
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
                    this.d.c(this, new cxd((Object) this, (Object) f, false, (byte) 6));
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
