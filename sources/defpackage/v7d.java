package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class v7d {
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
        f = unsafe.objectFieldOffset(v7d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(v7d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(v7d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(v7d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(v7d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(v7d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ex.a.getIntVolatile(this, g) - ex.a.getIntVolatile(this, e);
    }

    public final snb b() {
        snb snbVar;
        while (true) {
            Unsafe unsafe = ex.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            v7d v7dVar = this;
            if (unsafe.compareAndSwapInt(v7dVar, j, intVolatile, intVolatile + 1) && (snbVar = (snb) v7dVar.a.getAndSet(i, null)) != null) {
                if (snbVar.b) {
                    c.decrementAndGet(v7dVar);
                }
                return snbVar;
            }
            this = v7dVar;
        }
    }

    public final snb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        snb snbVar = (snb) atomicReferenceArray.get(i2);
        if (snbVar == null || snbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, snbVar, null)) {
            if (atomicReferenceArray.get(i2) != snbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return snbVar;
    }
}
