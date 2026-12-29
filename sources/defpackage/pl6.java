package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class pl6 {
    public static final mv2 e;
    public static final long f;
    public static final long g;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    static {
        Unsafe unsafe = ny.a;
        f = unsafe.objectFieldOffset(pl6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(pl6.class.getDeclaredField("_state$volatile"));
        e = new mv2("REMOVE_FROZEN", (byte) 3);
    }

    public pl6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            rfe.b("Check failed.");
            throw null;
        }
        rfe.b("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        pl6 pl6Var = this;
        while (true) {
            Unsafe unsafe = ny.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(pl6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                if ((longVolatile & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = pl6Var.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                boolean z = pl6Var.b;
                AtomicReferenceArray atomicReferenceArray = pl6Var.d;
                if (!z && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = pl6Var.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    if (unsafe.compareAndSwapLong(pl6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i3 & i2, runnable);
                        pl6 pl6Var2 = this;
                        while ((ny.a.getLongVolatile(pl6Var2, j) & 1152921504606846976L) != 0) {
                            pl6Var2 = pl6Var2.c();
                            AtomicReferenceArray atomicReferenceArray2 = pl6Var2.d;
                            int i5 = pl6Var2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof ol6) && ((ol6) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                                continue;
                            } else {
                                pl6Var2 = null;
                                continue;
                            }
                            if (pl6Var2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    pl6Var = this;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = ny.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            pl6 pl6Var = this;
            if (ny.a.compareAndSwapLong(pl6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = pl6Var;
        }
    }

    public final pl6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ny.a;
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
            Unsafe unsafe3 = ny.a;
            long j3 = f;
            pl6 pl6Var = (pl6) unsafe3.getObjectVolatile(this, j3);
            if (pl6Var != null) {
                return pl6Var;
            }
            pl6 pl6Var2 = new pl6(this.a << 1, this.b);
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
                    obj = new ol6(i);
                }
                pl6Var2.d.set(pl6Var2.c & i, obj);
                i++;
            }
            ny.a.putLongVolatile(pl6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = ny.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, pl6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    public final java.lang.Object d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl6.d():java.lang.Object");
    }
}
