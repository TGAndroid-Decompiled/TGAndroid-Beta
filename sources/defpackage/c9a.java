package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class c9a {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final ib1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(c9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(c9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(c9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(c9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(c9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public c9a() {
        e9a e9aVar = new e9a(0L, null, 2);
        this.head$volatile = e9aVar;
        this.tail$volatile = e9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ib1(this, (byte) 2);
    }

    public final void a(defpackage.hn7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.a(hn7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c9a.b():void");
    }
}
