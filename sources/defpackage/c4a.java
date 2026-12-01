package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;
public abstract class c4a extends qs2 implements xq7 {
    public static final AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(c4a.class, "cleanedAndPointers$volatile");
    public static final long f = dx.a.objectFieldOffset(c4a.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile int cleanedAndPointers$volatile;
    public final long d;

    public c4a(long j, c4a c4aVar, int i) {
        super(c4aVar);
        this.d = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override
    public final boolean d() {
        if (dx.a.getIntVolatile(this, f) == g() && c() != null) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (e.addAndGet(this, -65536) == g() && c() != null) {
            return true;
        }
        return false;
    }

    public abstract int g();

    public abstract void h(int i, qy2 qy2Var);

    public final void i() {
        if (e.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = dx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            c4a c4aVar = this;
            if (unsafe.compareAndSwapInt(c4aVar, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = c4aVar;
        }
    }
}
