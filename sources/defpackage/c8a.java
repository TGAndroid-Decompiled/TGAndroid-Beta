package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class c8a {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final wa1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ex.a;
        f = unsafe.objectFieldOffset(c8a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(c8a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(c8a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(c8a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(c8a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(c8a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public c8a() {
        e8a e8aVar = new e8a(0L, null, 2);
        this.head$volatile = e8aVar;
        this.tail$volatile = e8aVar;
        this._availablePermits$volatile = 1;
        this.a = new wa1(this, (byte) 2);
    }

    public final void a(defpackage.im7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8a.a(im7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c8a.b():void");
    }
}
