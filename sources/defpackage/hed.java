package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class hed {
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
        f = unsafe.objectFieldOffset(hed.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(hed.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(hed.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(hed.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(hed.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(hed.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final ztb b() {
        ztb ztbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            hed hedVar = this;
            if (unsafe.compareAndSwapInt(hedVar, j, intVolatile, intVolatile + 1) && (ztbVar = (ztb) hedVar.a.getAndSet(i, null)) != null) {
                if (ztbVar.b) {
                    c.decrementAndGet(hedVar);
                }
                return ztbVar;
            }
            this = hedVar;
        }
    }

    public final ztb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        ztb ztbVar = (ztb) atomicReferenceArray.get(i2);
        if (ztbVar == null || ztbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, ztbVar, null)) {
            if (atomicReferenceArray.get(i2) != ztbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return ztbVar;
    }
}
