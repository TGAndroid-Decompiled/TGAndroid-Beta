package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public final class a96 extends rz2 implements bg3 {
    public static final AtomicIntegerFieldUpdater n = AtomicIntegerFieldUpdater.newUpdater(a96.class, "runningWorkers$volatile");
    public static final long r = wx.a.objectFieldOffset(a96.class.getDeclaredField("runningWorkers$volatile"));
    public final bg3 c;
    public final rz2 d;
    public final int e;
    public final ni6 f;
    public final Object h;
    private volatile int runningWorkers$volatile;

    public a96(rz2 rz2Var, int i) {
        bg3 bg3Var;
        if (rz2Var instanceof bg3) {
            bg3Var = (bg3) rz2Var;
        } else {
            bg3Var = null;
        }
        this.c = bg3Var == null ? gd3.a : bg3Var;
        this.d = rz2Var;
        this.e = i;
        this.f = new ni6();
        this.h = new Object();
    }

    @Override
    public final lr3 a(long j, h0c h0cVar, oz2 oz2Var) {
        return this.c.a(j, h0cVar, oz2Var);
    }

    @Override
    public final void b(long j, bc1 bc1Var) {
        this.c.b(j, bc1Var);
    }

    @Override
    public final void c(oz2 oz2Var, Runnable runnable) {
        this.f.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = n;
        Unsafe unsafe = wx.a;
        long j = r;
        if (unsafe.getIntVolatile(this, j) < this.e) {
            synchronized (this.h) {
                if (unsafe.getIntVolatile(this, j) >= this.e) {
                    return;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
                Runnable f = f();
                if (f != null) {
                    this.d.c(this, new xyd((Object) this, (Object) f, false, (byte) 6));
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
