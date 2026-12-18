package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class gla {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final zc1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ey.a;
        f = unsafe.objectFieldOffset(gla.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(gla.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(gla.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(gla.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(gla.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(gla.class.getDeclaredField("_availablePermits$volatile"));
    }

    public gla() {
        ila ilaVar = new ila(0L, null, 2);
        this.head$volatile = ilaVar;
        this.tail$volatile = ilaVar;
        this._availablePermits$volatile = 1;
        this.a = new zc1(this, (byte) 2);
    }

    public final void a(defpackage.kw7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gla.a(kw7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gla.b():void");
    }
}
