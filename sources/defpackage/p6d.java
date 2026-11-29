package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class p6d {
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
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(p6d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(p6d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(p6d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(p6d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(p6d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(p6d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return fy.a.getIntVolatile(this, g) - fy.a.getIntVolatile(this, e);
    }

    public final wmb b() {
        wmb wmbVar;
        while (true) {
            Unsafe unsafe = fy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            p6d p6dVar = this;
            if (unsafe.compareAndSwapInt(p6dVar, j, intVolatile, intVolatile + 1) && (wmbVar = (wmb) p6dVar.a.getAndSet(i, null)) != null) {
                if (wmbVar.b) {
                    c.decrementAndGet(p6dVar);
                }
                return wmbVar;
            }
            this = p6dVar;
        }
    }

    public final wmb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wmb wmbVar = (wmb) atomicReferenceArray.get(i2);
        if (wmbVar == null || wmbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, wmbVar, null)) {
            if (atomicReferenceArray.get(i2) != wmbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return wmbVar;
    }
}
