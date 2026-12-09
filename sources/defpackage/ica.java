package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class ica {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final fc1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = cy.a;
        f = unsafe.objectFieldOffset(ica.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(ica.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(ica.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(ica.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(ica.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(ica.class.getDeclaredField("_availablePermits$volatile"));
    }

    public ica() {
        kca kcaVar = new kca(0L, null, 2);
        this.head$volatile = kcaVar;
        this.tail$volatile = kcaVar;
        this._availablePermits$volatile = 1;
        this.a = new fc1(this, (byte) 2);
    }

    public final void a(defpackage.wp7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ica.a(wp7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ica.b():void");
    }
}
