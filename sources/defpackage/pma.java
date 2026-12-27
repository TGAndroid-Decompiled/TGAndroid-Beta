package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class pma {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final sd1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = cz.a;
        f = unsafe.objectFieldOffset(pma.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(pma.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(pma.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(pma.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(pma.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(pma.class.getDeclaredField("_availablePermits$volatile"));
    }

    public pma() {
        rma rmaVar = new rma(0L, null, 2);
        this.head$volatile = rmaVar;
        this.tail$volatile = rmaVar;
        this._availablePermits$volatile = 1;
        this.a = new sd1(this, (byte) 2);
    }

    public final void a(defpackage.rx7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pma.a(rx7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pma.b():void");
    }
}
