package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class fed {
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
        f = unsafe.objectFieldOffset(fed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(fed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(fed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(fed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(fed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(fed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final wtb b() {
        wtb wtbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            fed fedVar = this;
            if (unsafe.compareAndSwapInt(fedVar, j, intVolatile, intVolatile + 1) && (wtbVar = (wtb) fedVar.a.getAndSet(i, null)) != null) {
                if (wtbVar.b) {
                    c.decrementAndGet(fedVar);
                }
                return wtbVar;
            }
            this = fedVar;
        }
    }

    public final wtb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        wtb wtbVar = (wtb) atomicReferenceArray.get(i2);
        if (wtbVar == null || wtbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, wtbVar, null)) {
            if (atomicReferenceArray.get(i2) != wtbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return wtbVar;
    }
}
