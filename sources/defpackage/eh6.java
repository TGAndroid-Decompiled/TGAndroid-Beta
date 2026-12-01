package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class eh6 {
    public static final yd3 e;
    public static final long f;
    public static final long g;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    static {
        Unsafe unsafe = dx.a;
        f = unsafe.objectFieldOffset(eh6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(eh6.class.getDeclaredField("_state$volatile"));
        e = new yd3("REMOVE_FROZEN", (byte) 2);
    }

    public eh6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            rmb.g("Check failed.");
            throw null;
        }
        rmb.g("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        eh6 eh6Var = this;
        while (true) {
            Unsafe unsafe = dx.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(eh6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                if ((longVolatile & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = eh6Var.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                boolean z = eh6Var.b;
                AtomicReferenceArray atomicReferenceArray = eh6Var.d;
                if (!z && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = eh6Var.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    if (unsafe.compareAndSwapLong(eh6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i3 & i2, runnable);
                        eh6 eh6Var2 = this;
                        while ((dx.a.getLongVolatile(eh6Var2, j) & 1152921504606846976L) != 0) {
                            eh6Var2 = eh6Var2.c();
                            AtomicReferenceArray atomicReferenceArray2 = eh6Var2.d;
                            int i5 = eh6Var2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof dh6) && ((dh6) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                                continue;
                            } else {
                                eh6Var2 = null;
                                continue;
                            }
                            if (eh6Var2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    eh6Var = this;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = dx.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            eh6 eh6Var = this;
            if (dx.a.compareAndSwapLong(eh6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = eh6Var;
        }
    }

    public final eh6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = dx.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = dx.a;
            long j3 = f;
            eh6 eh6Var = (eh6) unsafe3.getObjectVolatile(this, j3);
            if (eh6Var != null) {
                return eh6Var;
            }
            eh6 eh6Var2 = new eh6(this.a << 1, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new dh6(i);
                }
                eh6Var2.d.set(eh6Var2.c & i, obj);
                i++;
            }
            dx.a.putLongVolatile(eh6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = dx.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, eh6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    public final java.lang.Object d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh6.d():java.lang.Object");
    }
}
