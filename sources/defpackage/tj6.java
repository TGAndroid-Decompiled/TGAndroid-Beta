package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class tj6 {
    public static final qv2 e;
    public static final long f;
    public static final long g;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    static {
        Unsafe unsafe = ay.a;
        f = unsafe.objectFieldOffset(tj6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(tj6.class.getDeclaredField("_state$volatile"));
        e = new qv2("REMOVE_FROZEN", (byte) 3);
    }

    public tj6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            xpb.d("Check failed.");
            throw null;
        }
        xpb.d("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        tj6 tj6Var = this;
        while (true) {
            Unsafe unsafe = ay.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(tj6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                if ((longVolatile & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = tj6Var.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                boolean z = tj6Var.b;
                AtomicReferenceArray atomicReferenceArray = tj6Var.d;
                if (!z && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = tj6Var.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    if (unsafe.compareAndSwapLong(tj6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i3 & i2, runnable);
                        tj6 tj6Var2 = this;
                        while ((ay.a.getLongVolatile(tj6Var2, j) & 1152921504606846976L) != 0) {
                            tj6Var2 = tj6Var2.c();
                            AtomicReferenceArray atomicReferenceArray2 = tj6Var2.d;
                            int i5 = tj6Var2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof sj6) && ((sj6) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                                continue;
                            } else {
                                tj6Var2 = null;
                                continue;
                            }
                            if (tj6Var2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    tj6Var = this;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = ay.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            tj6 tj6Var = this;
            if (ay.a.compareAndSwapLong(tj6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = tj6Var;
        }
    }

    public final tj6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = ay.a;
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
            Unsafe unsafe3 = ay.a;
            long j3 = f;
            tj6 tj6Var = (tj6) unsafe3.getObjectVolatile(this, j3);
            if (tj6Var != null) {
                return tj6Var;
            }
            tj6 tj6Var2 = new tj6(this.a << 1, this.b);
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
                    obj = new sj6(i);
                }
                tj6Var2.d.set(tj6Var2.c & i, obj);
                i++;
            }
            ay.a.putLongVolatile(tj6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = ay.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, tj6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    public final java.lang.Object d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj6.d():java.lang.Object");
    }
}
