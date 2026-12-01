package defpackage;

import java.io.IOException;
public final class tec {
    public static sec a(Object obj) {
        xw4 xw4Var = (xw4) obj;
        sec secVar = xw4Var.unknownFields;
        if (secVar == sec.f) {
            sec secVar2 = new sec(0, new int[8], new Object[8], true);
            xw4Var.unknownFields = secVar2;
            return secVar2;
        }
        return secVar;
    }

    public static boolean b(int i, mf0 mf0Var, Object obj) {
        yl2 yl2Var = (yl2) mf0Var.d;
        int i2 = mf0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            return false;
                        }
                        if (i4 == 5) {
                            mf0Var.B(5);
                            ((sec) obj).c((i3 << 3) | 5, Integer.valueOf(yl2Var.j()));
                            return true;
                        }
                        throw bv5.b();
                    }
                    sec secVar = new sec(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (mf0Var.c() != Integer.MAX_VALUE && b(i7, mf0Var, secVar)) {
                        }
                        if (i6 == mf0Var.a) {
                            if (secVar.e) {
                                secVar.e = false;
                            }
                            ((sec) obj).c(i5 | 3, secVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((sec) obj).c((i3 << 3) | 2, mf0Var.h());
                return true;
            }
            mf0Var.B(1);
            ((sec) obj).c((i3 << 3) | 1, Long.valueOf(yl2Var.k()));
            return true;
        }
        mf0Var.B(0);
        ((sec) obj).c(i3 << 3, Long.valueOf(yl2Var.n()));
        return true;
    }
}
