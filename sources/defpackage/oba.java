package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class oba {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final ac1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = wx.a;
        f = unsafe.objectFieldOffset(oba.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(oba.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(oba.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(oba.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(oba.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(oba.class.getDeclaredField("_availablePermits$volatile"));
    }

    public oba() {
        qba qbaVar = new qba(0L, null, 2);
        this.head$volatile = qbaVar;
        this.tail$volatile = qbaVar;
        this._availablePermits$volatile = 1;
        this.a = new ac1(this, (byte) 2);
    }

    public final void a(defpackage.po7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oba.a(po7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oba.b():void");
    }
}
