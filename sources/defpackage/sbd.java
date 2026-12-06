package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class sbd {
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
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(sbd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(sbd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(sbd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(sbd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(sbd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(sbd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return wx.a.getIntVolatile(this, g) - wx.a.getIntVolatile(this, e);
    }

    public final mrb b() {
        mrb mrbVar;
        while (true) {
            Unsafe unsafe = wx.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            sbd sbdVar = this;
            if (unsafe.compareAndSwapInt(sbdVar, j, intVolatile, intVolatile + 1) && (mrbVar = (mrb) sbdVar.a.getAndSet(i, null)) != null) {
                if (mrbVar.b) {
                    c.decrementAndGet(sbdVar);
                }
                return mrbVar;
            }
            this = sbdVar;
        }
    }

    public final mrb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        mrb mrbVar = (mrb) atomicReferenceArray.get(i2);
        if (mrbVar == null || mrbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, mrbVar, null)) {
            if (atomicReferenceArray.get(i2) != mrbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return mrbVar;
    }
}
