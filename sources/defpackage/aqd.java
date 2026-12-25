package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class aqd {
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
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(aqd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(aqd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(aqd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(aqd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(aqd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(aqd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ez.a.getIntVolatile(this, g) - ez.a.getIntVolatile(this, e);
    }

    public final y2c b() {
        y2c y2cVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            aqd aqdVar = this;
            if (unsafe.compareAndSwapInt(aqdVar, j, intVolatile, intVolatile + 1) && (y2cVar = (y2c) aqdVar.a.getAndSet(i, null)) != null) {
                if (y2cVar.b) {
                    c.decrementAndGet(aqdVar);
                }
                return y2cVar;
            }
            this = aqdVar;
        }
    }

    public final y2c c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        y2c y2cVar = (y2c) atomicReferenceArray.get(i2);
        if (y2cVar == null || y2cVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, y2cVar, null)) {
            if (atomicReferenceArray.get(i2) != y2cVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return y2cVar;
    }
}
