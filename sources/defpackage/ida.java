package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class ida {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final ic1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(ida.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(ida.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(ida.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(ida.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(ida.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(ida.class.getDeclaredField("_availablePermits$volatile"));
    }

    public ida() {
        kda kdaVar = new kda(0L, null, 2);
        this.head$volatile = kdaVar;
        this.tail$volatile = kdaVar;
        this._availablePermits$volatile = 1;
        this.a = new ic1(this, (byte) 2);
    }

    public final void a(defpackage.iq7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ida.a(iq7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ida.b():void");
    }
}
