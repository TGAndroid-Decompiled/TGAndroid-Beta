package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class jed {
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
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(jed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(jed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(jed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(jed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(jed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(jed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final cub b() {
        cub cubVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            jed jedVar = this;
            if (unsafe.compareAndSwapInt(jedVar, j, intVolatile, intVolatile + 1) && (cubVar = (cub) jedVar.a.getAndSet(i, null)) != null) {
                if (cubVar.b) {
                    c.decrementAndGet(jedVar);
                }
                return cubVar;
            }
            this = jedVar;
        }
    }

    public final cub c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        cub cubVar = (cub) atomicReferenceArray.get(i2);
        if (cubVar == null || cubVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, cubVar, null)) {
            if (atomicReferenceArray.get(i2) != cubVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return cubVar;
    }
}
