package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class v6a {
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
        f = unsafe.objectFieldOffset(v6a.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(v6a.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(v6a.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(v6a.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(v6a.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(v6a.class.getDeclaredField("_availablePermits$volatile"));
    }

    public v6a() {
        x6a x6aVar = new x6a(0L, null, 2);
        this.head$volatile = x6aVar;
        this.tail$volatile = x6aVar;
        this._availablePermits$volatile = 1;
        this.a = new wa1(this, (byte) 2);
    }

    public final void a(defpackage.gl7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6a.a(gl7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v6a.b():void");
    }
}
