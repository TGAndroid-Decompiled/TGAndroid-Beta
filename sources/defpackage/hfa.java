package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class hfa {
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
        f = unsafe.objectFieldOffset(hfa.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(hfa.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(hfa.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(hfa.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(hfa.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(hfa.class.getDeclaredField("_availablePermits$volatile"));
    }

    public hfa() {
        jfa jfaVar = new jfa(0L, null, 2);
        this.head$volatile = jfaVar;
        this.tail$volatile = jfaVar;
        this._availablePermits$volatile = 1;
        this.a = new fc1(this, (byte) 2);
    }

    public final void a(defpackage.nr7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hfa.a(nr7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hfa.b():void");
    }
}
