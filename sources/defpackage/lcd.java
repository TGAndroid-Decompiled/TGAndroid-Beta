package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class lcd {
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
        f = unsafe.objectFieldOffset(lcd.class.getDeclaredField("lastScheduledTask$volatile"));
        b = AtomicIntegerFieldUpdater.newUpdater(lcd.class, "producerIndex$volatile");
        g = unsafe.objectFieldOffset(lcd.class.getDeclaredField("producerIndex$volatile"));
        e = unsafe.objectFieldOffset(lcd.class.getDeclaredField("consumerIndex$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(lcd.class, "blockingTasksInBuffer$volatile");
        d = unsafe.objectFieldOffset(lcd.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final int a() {
        return cy.a.getIntVolatile(this, g) - cy.a.getIntVolatile(this, e);
    }

    public final hsb b() {
        hsb hsbVar;
        while (true) {
            Unsafe unsafe = cy.a;
            long j = e;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, g) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            lcd lcdVar = this;
            if (unsafe.compareAndSwapInt(lcdVar, j, intVolatile, intVolatile + 1) && (hsbVar = (hsb) lcdVar.a.getAndSet(i, null)) != null) {
                if (hsbVar.b) {
                    c.decrementAndGet(lcdVar);
                }
                return hsbVar;
            }
            this = lcdVar;
        }
    }

    public final hsb c(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        hsb hsbVar = (hsb) atomicReferenceArray.get(i2);
        if (hsbVar == null || hsbVar.b != z) {
            return null;
        }
        while (!atomicReferenceArray.compareAndSet(i2, hsbVar, null)) {
            if (atomicReferenceArray.get(i2) != hsbVar) {
                return null;
            }
        }
        if (z) {
            c.decrementAndGet(this);
        }
        return hsbVar;
    }
}
