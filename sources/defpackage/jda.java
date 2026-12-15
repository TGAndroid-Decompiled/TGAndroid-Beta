package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public class jda {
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
        f = unsafe.objectFieldOffset(jda.class.getDeclaredField("head$volatile"));
        b = AtomicLongFieldUpdater.newUpdater(jda.class, "deqIdx$volatile");
        g = unsafe.objectFieldOffset(jda.class.getDeclaredField("tail$volatile"));
        c = AtomicLongFieldUpdater.newUpdater(jda.class, "enqIdx$volatile");
        d = AtomicIntegerFieldUpdater.newUpdater(jda.class, "_availablePermits$volatile");
        e = unsafe.objectFieldOffset(jda.class.getDeclaredField("_availablePermits$volatile"));
    }

    public jda() {
        lda ldaVar = new lda(0L, null, 2);
        this.head$volatile = ldaVar;
        this.tail$volatile = ldaVar;
        this._availablePermits$volatile = 1;
        this.a = new ic1(this, (byte) 2);
    }

    public final void a(defpackage.jq7 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jda.a(jq7):void");
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jda.b():void");
    }
}
