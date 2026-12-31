package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class icg {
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
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(icg.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(icg.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(icg.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(icg.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(icg.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(icg.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return jy.a.getIntVolatile(this, g) - jy.a.getIntVolatile(this, e);
    }

    public final vqe b() {
        vqe vqeVar;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            icg icgVar = this;
            if (unsafe.compareAndSwapInt(icgVar, j, intVolatile, intVolatile + 1) && (vqeVar = (vqe) icgVar.a.getAndSet(i, null)) != null) {
                if (vqeVar.b) {
                    c.decrementAndGet(icgVar);
                }
                return vqeVar;
            }
            this = icgVar;
        }
    }

    public final vqe c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        vqe vqeVar = (vqe) atomicReferenceArray.get(i2);
        if (vqeVar == null || vqeVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, vqeVar, null)) {
            if (atomicReferenceArray.get(i2) != vqeVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return vqeVar;
    }
}
