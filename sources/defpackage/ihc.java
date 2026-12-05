package defpackage;

import java.io.IOException;
public final class ihc {
    public static hhc a(Object obj) {
        by4 by4Var = (by4) obj;
        hhc hhcVar = by4Var.unknownFields;
        if (hhcVar == hhc.f) {
            hhc hhcVar2 = new hhc(0, new int[8], new Object[8], true);
            by4Var.unknownFields = hhcVar2;
            return hhcVar2;
        }
        return hhcVar;
    }

    public static boolean b(int i, ag0 ag0Var, Object obj) {
        mm2 mm2Var = (mm2) ag0Var.d;
        int i2 = ag0Var.a;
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
                            ag0Var.B(5);
                            ((hhc) obj).c((i3 << 3) | 5, Integer.valueOf(mm2Var.j()));
                            return true;
                        }
                        throw fw5.b();
                    }
                    hhc hhcVar = new hhc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (ag0Var.c() != Integer.MAX_VALUE && b(i7, ag0Var, hhcVar)) {
                        }
                        if (i6 == ag0Var.a) {
                            if (hhcVar.e) {
                                hhcVar.e = false;
                            }
                            ((hhc) obj).c(i5 | 3, hhcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((hhc) obj).c((i3 << 3) | 2, ag0Var.h());
                return true;
            }
            ag0Var.B(1);
            ((hhc) obj).c((i3 << 3) | 1, Long.valueOf(mm2Var.k()));
            return true;
        }
        ag0Var.B(0);
        ((hhc) obj).c(i3 << 3, Long.valueOf(mm2Var.n()));
        return true;
    }
}
