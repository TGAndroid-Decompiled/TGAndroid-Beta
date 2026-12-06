package defpackage;

import java.io.IOException;
public final class phc {
    public static ohc a(Object obj) {
        hy4 hy4Var = (hy4) obj;
        ohc ohcVar = hy4Var.unknownFields;
        if (ohcVar == ohc.f) {
            ohc ohcVar2 = new ohc(0, new int[8], new Object[8], true);
            hy4Var.unknownFields = ohcVar2;
            return ohcVar2;
        }
        return ohcVar;
    }

    public static boolean b(int i, fg0 fg0Var, Object obj) {
        qm2 qm2Var = (qm2) fg0Var.d;
        int i2 = fg0Var.a;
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
                            fg0Var.B(5);
                            ((ohc) obj).c((i3 << 3) | 5, Integer.valueOf(qm2Var.j()));
                            return true;
                        }
                        throw kw5.b();
                    }
                    ohc ohcVar = new ohc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (fg0Var.c() != Integer.MAX_VALUE && b(i7, fg0Var, ohcVar)) {
                        }
                        if (i6 == fg0Var.a) {
                            if (ohcVar.e) {
                                ohcVar.e = false;
                            }
                            ((ohc) obj).c(i5 | 3, ohcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((ohc) obj).c((i3 << 3) | 2, fg0Var.h());
                return true;
            }
            fg0Var.B(1);
            ((ohc) obj).c((i3 << 3) | 1, Long.valueOf(qm2Var.k()));
            return true;
        }
        fg0Var.B(0);
        ((ohc) obj).c(i3 << 3, Long.valueOf(qm2Var.n()));
        return true;
    }
}
