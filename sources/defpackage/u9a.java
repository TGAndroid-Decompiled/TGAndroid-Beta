package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class u9a {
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
        f = unsafe.objectFieldOffset(u9a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(u9a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(u9a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(u9a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(u9a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(u9a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public u9a() {
        w9a w9aVar = new w9a(0L, null, 2);
        this.head$volatile = w9aVar;
        this.tail$volatile = w9aVar;
        this._availablePermits$volatile = 1;
        this.a = new ub1(this, (byte) 2);
    }

    public final void a(defpackage.xn7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9a.a(xn7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u9a.b():void");
    }
}
