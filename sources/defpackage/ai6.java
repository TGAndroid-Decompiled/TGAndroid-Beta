package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class ai6 {
    public static final ju5 e;
    public static final long f;
    public static final long g;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    static {
        Unsafe unsafe = rx.a;
        f = unsafe.objectFieldOffset(ai6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(ai6.class.getDeclaredField("_state$volatile"));
        e = new ju5("REMOVE_FROZEN");
    }

    public ai6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            knb.g("Check failed.");
            throw null;
        }
        knb.g("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        ai6 ai6Var = this;
        while (true) {
            Unsafe unsafe = rx.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(ai6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                if ((longVolatile & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = ai6Var.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                boolean z = ai6Var.b;
                AtomicReferenceArray atomicReferenceArray = ai6Var.d;
                if (!z && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = ai6Var.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    if (unsafe.compareAndSwapLong(ai6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i3 & i2, runnable);
                        ai6 ai6Var2 = this;
                        while ((rx.a.getLongVolatile(ai6Var2, j) & 1152921504606846976L) != 0) {
                            ai6Var2 = ai6Var2.c();
                            AtomicReferenceArray atomicReferenceArray2 = ai6Var2.d;
                            int i5 = ai6Var2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof zh6) && ((zh6) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                                continue;
                            } else {
                                ai6Var2 = null;
                                continue;
                            }
                            if (ai6Var2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    ai6Var = this;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = rx.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            ai6 ai6Var = this;
            if (rx.a.compareAndSwapLong(ai6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = ai6Var;
        }
    }

    public final ai6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = rx.a;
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
            Unsafe unsafe3 = rx.a;
            long j3 = f;
            ai6 ai6Var = (ai6) unsafe3.getObjectVolatile(this, j3);
            if (ai6Var != null) {
                return ai6Var;
            }
            ai6 ai6Var2 = new ai6(this.a << 1, this.b);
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
                    obj = new zh6(i);
                }
                ai6Var2.d.set(ai6Var2.c & i, obj);
                i++;
            }
            rx.a.putLongVolatile(ai6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = rx.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, ai6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    public final java.lang.Object d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai6.d():java.lang.Object");
    }
}
