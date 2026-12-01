package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class v8d {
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
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(v8d.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(v8d.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(v8d.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(v8d.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(v8d.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(v8d.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return dx.a.getIntVolatile(this, g) - dx.a.getIntVolatile(this, e);
    }

    public final vob b() {
        vob vobVar;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            v8d v8dVar = this;
            if (unsafe.compareAndSwapInt(v8dVar, j, intVolatile, intVolatile + 1) && (vobVar = (vob) v8dVar.a.getAndSet(i, null)) != null) {
                if (vobVar.b) {
                    c.decrementAndGet(v8dVar);
                }
                return vobVar;
            }
            this = v8dVar;
        }
    }

    public final vob c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        vob vobVar = (vob) atomicReferenceArray.get(i2);
        if (vobVar == null || vobVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, vobVar, null)) {
            if (atomicReferenceArray.get(i2) != vobVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return vobVar;
    }
}
