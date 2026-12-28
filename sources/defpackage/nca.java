package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class nca {
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    public static final AtomicIntegerFieldUpdater d;
    public static final long e;
    public static final long f;
    public static final long g;
    private volatile int _availablePermits$volatile;
    public final kc1 a;
    private volatile long deqIdx$volatile;
    private volatile long enqIdx$volatile;
    private volatile Object head$volatile;
    private volatile Object tail$volatile;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(nca.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(nca.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(nca.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(nca.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(nca.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(nca.class.getDeclaredField("_availablePermits$volatile"));
    }

    public nca() {
        pca pcaVar = new pca(0L, null, 2);
        this.head$volatile = pcaVar;
        this.tail$volatile = pcaVar;
        this._availablePermits$volatile = 1;
        this.a = new kc1(this, (byte) 2);
    }

    public final void a(defpackage.nq7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nca.a(nq7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nca.b():void");
    }
}
