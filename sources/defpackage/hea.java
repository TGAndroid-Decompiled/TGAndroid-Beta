package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class hea {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final lc1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(hea.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(hea.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(hea.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(hea.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(hea.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(hea.class.getDeclaredField("_availablePermits$volatile"));
    }

    public hea() {
        jea jeaVar = new jea(0L, null, 2);
        this.head$volatile = jeaVar;
        this.tail$volatile = jeaVar;
        this._availablePermits$volatile = 1;
        this.a = new lc1(this, (byte) 2);
    }

    public final void a(defpackage.sr7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.a(sr7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hea.b():void");
    }
}
