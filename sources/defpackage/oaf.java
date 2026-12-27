package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class oaf {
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
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(oaf.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(oaf.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(oaf.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(oaf.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(oaf.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(oaf.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cz.a.getIntVolatile(this, g) - cz.a.getIntVolatile(this, e);
    }

    public final jnd b() {
        jnd jndVar;
        while (true) {
            Unsafe unsafe = cz.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            oaf oafVar = this;
            if (unsafe.compareAndSwapInt(oafVar, j, intVolatile, intVolatile + 1) && (jndVar = (jnd) oafVar.a.getAndSet(i, null)) != null) {
                if (jndVar.b) {
                    c.decrementAndGet(oafVar);
                }
                return jndVar;
            }
            this = oafVar;
        }
    }

    public final jnd c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        jnd jndVar = (jnd) atomicReferenceArray.get(i2);
        if (jndVar == null || jndVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, jndVar, null)) {
            if (atomicReferenceArray.get(i2) != jndVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return jndVar;
    }
}
