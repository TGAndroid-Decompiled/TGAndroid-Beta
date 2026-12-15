package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class fda {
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
        f = unsafe.objectFieldOffset(fda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(fda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(fda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(fda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(fda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(fda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public fda() {
        hda hdaVar = new hda(0L, null, 2);
        this.head$volatile = hdaVar;
        this.tail$volatile = hdaVar;
        this._availablePermits$volatile = 1;
        this.a = new ic1(this, (byte) 2);
    }

    public final void a(defpackage.fq7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fda.a(fq7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fda.b():void");
    }
}
