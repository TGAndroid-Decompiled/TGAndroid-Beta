package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class dcd {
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
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(dcd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(dcd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(dcd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(dcd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(dcd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(dcd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ay.a.getIntVolatile(this, g) - ay.a.getIntVolatile(this, e);
    }

    public final dsb b() {
        dsb dsbVar;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            dcd dcdVar = this;
            if (unsafe.compareAndSwapInt(dcdVar, j, intVolatile, intVolatile + 1) && (dsbVar = (dsb) dcdVar.a.getAndSet(i, null)) != null) {
                if (dsbVar.b) {
                    c.decrementAndGet(dcdVar);
                }
                return dsbVar;
            }
            this = dcdVar;
        }
    }

    public final dsb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        dsb dsbVar = (dsb) atomicReferenceArray.get(i2);
        if (dsbVar == null || dsbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, dsbVar, null)) {
            if (atomicReferenceArray.get(i2) != dsbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return dsbVar;
    }
}
