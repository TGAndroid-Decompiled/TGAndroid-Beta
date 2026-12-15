package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class lda {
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
        f = unsafe.objectFieldOffset(lda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(lda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(lda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(lda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(lda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(lda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public lda() {
        nda ndaVar = new nda(0L, null, 2);
        this.head$volatile = ndaVar;
        this.tail$volatile = ndaVar;
        this._availablePermits$volatile = 1;
        this.a = new ic1(this, (byte) 2);
    }

    public final void a(defpackage.lq7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lda.a(lq7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lda.b():void");
    }
}
