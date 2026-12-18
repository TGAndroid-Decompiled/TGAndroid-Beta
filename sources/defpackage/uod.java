package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class uod {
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
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(uod.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(uod.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(uod.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(uod.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(uod.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(uod.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ey.a.getIntVolatile(this, g) - ey.a.getIntVolatile(this, e);
    }

    public final d2c b() {
        d2c d2cVar;
        while (true) {
            Unsafe unsafe = ey.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            uod uodVar = this;
            if (unsafe.compareAndSwapInt(uodVar, j, intVolatile, intVolatile + 1) && (d2cVar = (d2c) uodVar.a.getAndSet(i, null)) != null) {
                if (d2cVar.b) {
                    c.decrementAndGet(uodVar);
                }
                return d2cVar;
            }
            this = uodVar;
        }
    }

    public final d2c c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        d2c d2cVar = (d2c) atomicReferenceArray.get(i2);
        if (d2cVar == null || d2cVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, d2cVar, null)) {
            if (atomicReferenceArray.get(i2) != d2cVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return d2cVar;
    }
}
