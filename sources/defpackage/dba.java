package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class dba {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final vb1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(dba.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(dba.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(dba.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(dba.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(dba.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(dba.class.getDeclaredField("_availablePermits$volatile"));
    }

    public dba() {
        fba fbaVar = new fba(0L, null, 2);
        this.head$volatile = fbaVar;
        this.tail$volatile = fbaVar;
        this._availablePermits$volatile = 1;
        this.a = new vb1(this, (byte) 2);
    }

    public final void a(defpackage.jo7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dba.a(jo7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dba.b():void");
    }
}
