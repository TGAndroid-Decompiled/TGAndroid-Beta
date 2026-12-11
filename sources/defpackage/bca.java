package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class bca {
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
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(bca.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(bca.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(bca.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(bca.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(bca.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(bca.class.getDeclaredField("_availablePermits$volatile"));
    }

    public bca() {
        dca dcaVar = new dca(0L, null, 2);
        this.head$volatile = dcaVar;
        this.tail$volatile = dcaVar;
        this._availablePermits$volatile = 1;
        this.a = new fc1(this, (byte) 2);
    }

    public final void a(defpackage.jp7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bca.a(jp7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bca.b():void");
    }
}
