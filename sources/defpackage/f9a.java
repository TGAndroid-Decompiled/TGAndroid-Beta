package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class f9a {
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
        f = unsafe.objectFieldOffset(f9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(f9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(f9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(f9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(f9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(f9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public f9a() {
        h9a h9aVar = new h9a(0L, null, 2);
        this.head$volatile = h9aVar;
        this.tail$volatile = h9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ib1(this, (byte) 2);
    }

    public final void a(defpackage.in7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9a.a(in7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f9a.b():void");
    }
}
