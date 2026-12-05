package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class mbd {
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
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(mbd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(mbd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(mbd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(mbd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(mbd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(mbd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return rx.a.getIntVolatile(this, g) - rx.a.getIntVolatile(this, e);
    }

    public final frb b() {
        frb frbVar;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            mbd mbdVar = this;
            if (unsafe.compareAndSwapInt(mbdVar, j, intVolatile, intVolatile + 1) && (frbVar = (frb) mbdVar.a.getAndSet(i, null)) != null) {
                if (frbVar.b) {
                    c.decrementAndGet(mbdVar);
                }
                return frbVar;
            }
            this = mbdVar;
        }
    }

    public final frb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        frb frbVar = (frb) atomicReferenceArray.get(i2);
        if (frbVar == null || frbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, frbVar, null)) {
            if (atomicReferenceArray.get(i2) != frbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return frbVar;
    }
}
