package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class c7a {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final wb1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = fy.a;
        f = unsafe.objectFieldOffset(c7a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(c7a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(c7a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c7a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(c7a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(c7a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public c7a() {
        e7a e7aVar = new e7a(0L, null, 2);
        this.head$volatile = e7aVar;
        this.tail$volatile = e7aVar;
        this._availablePermits$volatile = 1;
        this.a = new wb1(this, (byte) 2);
    }

    public final void a(defpackage.bm7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.a(bm7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.b():void");
    }
}
