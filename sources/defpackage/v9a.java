package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class v9a {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final ub1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = qx.a;
        f = unsafe.objectFieldOffset(v9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(v9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(v9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(v9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(v9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(v9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public v9a() {
        x9a x9aVar = new x9a(0L, null, 2);
        this.head$volatile = x9aVar;
        this.tail$volatile = x9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ub1(this, (byte) 2);
    }

    public final void a(defpackage.yn7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.a(yn7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v9a.b():void");
    }
}
