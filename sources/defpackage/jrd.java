package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class jrd {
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
        Unsafe unsafe = ez.a;
        f = unsafe.objectFieldOffset(jrd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(jrd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(jrd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(jrd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(jrd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(jrd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return ez.a.getIntVolatile(this, g) - ez.a.getIntVolatile(this, e);
    }

    public final e4c b() {
        e4c e4cVar;
        while (true) {
            Unsafe unsafe = ez.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            jrd jrdVar = this;
            if (unsafe.compareAndSwapInt(jrdVar, j, intVolatile, intVolatile + 1) && (e4cVar = (e4c) jrdVar.a.getAndSet(i, null)) != null) {
                if (e4cVar.b) {
                    c.decrementAndGet(jrdVar);
                }
                return e4cVar;
            }
            this = jrdVar;
        }
    }

    public final e4c c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        e4c e4cVar = (e4c) atomicReferenceArray.get(i2);
        if (e4cVar == null || e4cVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, e4cVar, null)) {
            if (atomicReferenceArray.get(i2) != e4cVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return e4cVar;
    }
}
