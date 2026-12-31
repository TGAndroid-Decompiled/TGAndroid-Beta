package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class f8a {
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
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(f8a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(f8a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(f8a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(f8a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(f8a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(f8a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public f8a() {
        h8a h8aVar = new h8a(0L, null, 2);
        this.head$volatile = h8aVar;
        this.tail$volatile = h8aVar;
        this._availablePermits$volatile = 1;
        this.a = new wb1(this, (byte) 2);
    }

    public final void a(defpackage.nn7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8a.a(nn7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8a.b():void");
    }
}
