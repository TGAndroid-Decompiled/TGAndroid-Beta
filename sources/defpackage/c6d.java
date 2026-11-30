package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class c6d {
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
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(c6d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(c6d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(c6d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(c6d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(c6d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(c6d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ex.a.getIntVolatile(this, g) - ex.a.getIntVolatile(this, e);
    }

    public final kmb b() {
        kmb kmbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            c6d c6dVar = this;
            if (unsafe.compareAndSwapInt(c6dVar, j, intVolatile, intVolatile + 1) && (kmbVar = (kmb) c6dVar.a.getAndSet(i, null)) != null) {
                if (kmbVar.b) {
                    c.decrementAndGet(c6dVar);
                }
                return kmbVar;
            }
            this = c6dVar;
        }
    }

    public final kmb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        kmb kmbVar = (kmb) atomicReferenceArray.get(i2);
        if (kmbVar == null || kmbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, kmbVar, null)) {
            if (atomicReferenceArray.get(i2) != kmbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return kmbVar;
    }
}
