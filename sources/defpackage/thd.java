package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class thd {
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
        f = unsafe.objectFieldOffset(thd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(thd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(thd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(thd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(thd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(thd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final jwb b() {
        jwb jwbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            thd thdVar = this;
            if (unsafe.compareAndSwapInt(thdVar, j, intVolatile, intVolatile + 1) && (jwbVar = (jwb) thdVar.a.getAndSet(i, null)) != null) {
                if (jwbVar.b) {
                    c.decrementAndGet(thdVar);
                }
                return jwbVar;
            }
            this = thdVar;
        }
    }

    public final jwb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        jwb jwbVar = (jwb) atomicReferenceArray.get(i2);
        if (jwbVar == null || jwbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, jwbVar, null)) {
            if (atomicReferenceArray.get(i2) != jwbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return jwbVar;
    }
}
