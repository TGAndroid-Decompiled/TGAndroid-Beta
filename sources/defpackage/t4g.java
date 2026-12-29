package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class t4g {
    public static final AtomicIntegerFieldUpdater b;
    public static final AtomicIntegerFieldUpdater c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer$volatile;
    private volatile int consumerIndex$volatile;
    private volatile Object lastScheduledTask$volatile;
    private volatile int producerIndex$volatile;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(t4g.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(t4g.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(t4g.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(t4g.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(t4g.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(t4g.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ny.a.getIntVolatile(this, g) - ny.a.getIntVolatile(this, e);
    }

    public final she b() {
        she sheVar;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            t4g t4gVar = this;
            if (unsafe.compareAndSwapInt(t4gVar, j, intVolatile, intVolatile + 1) && (sheVar = (she) t4gVar.a.getAndSet(i, null)) != null) {
                if (sheVar.b) {
                    c.decrementAndGet(t4gVar);
                }
                return sheVar;
            }
            this = t4gVar;
        }
    }

    public final she c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        she sheVar = (she) atomicReferenceArray.get(i2);
        if (sheVar == null || sheVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, sheVar, null)) {
            if (atomicReferenceArray.get(i2) != sheVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return sheVar;
    }
}
