package defpackage;

import java.io.IOException;
public final class fee {
    public static eee a(Object obj) {
        c45 c45Var = (c45) obj;
        eee eeeVar = c45Var.unknownFields;
        if (eeeVar == eee.f) {
            eee eeeVar2 = new eee(0, new int[8], new Object[8], true);
            c45Var.unknownFields = eeeVar2;
            return eeeVar2;
        }
        return eeeVar;
    }

    public static boolean b(int i, uh0 uh0Var, Object obj) {
        ep2 ep2Var = (ep2) uh0Var.d;
        int i2 = uh0Var.a;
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
                            uh0Var.B(5);
                            ((eee) obj).c((i3 << 3) | 5, Integer.valueOf(ep2Var.j()));
                            return true;
                        }
                        throw r46.b();
                    }
                    eee eeeVar = new eee(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (uh0Var.c() != Integer.MAX_VALUE && b(i7, uh0Var, eeeVar)) {
                        }
                        if (i6 == uh0Var.a) {
                            if (eeeVar.e) {
                                eeeVar.e = false;
                            }
                            ((eee) obj).c(i5 | 3, eeeVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((eee) obj).c((i3 << 3) | 2, uh0Var.h());
                return true;
            }
            uh0Var.B(1);
            ((eee) obj).c((i3 << 3) | 1, Long.valueOf(ep2Var.k()));
            return true;
        }
        uh0Var.B(0);
        ((eee) obj).c(i3 << 3, Long.valueOf(ep2Var.n()));
        return true;
    }
}
