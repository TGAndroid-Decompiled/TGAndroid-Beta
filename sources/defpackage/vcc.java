package defpackage;

import java.io.IOException;
public final class vcc {
    public static ucc a(Object obj) {
        bw4 bw4Var = (bw4) obj;
        ucc uccVar = bw4Var.unknownFields;
        if (uccVar == ucc.f) {
            ucc uccVar2 = new ucc(0, new int[8], new Object[8], true);
            bw4Var.unknownFields = uccVar2;
            return uccVar2;
        }
        return uccVar;
    }

    public static boolean b(int i, cg0 cg0Var, Object obj) {
        cm2 cm2Var = (cm2) cg0Var.d;
        int i2 = cg0Var.a;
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
                            cg0Var.B(5);
                            ((ucc) obj).c((i3 << 3) | 5, Integer.valueOf(cm2Var.j()));
                            return true;
                        }
                        throw wt5.b();
                    }
                    ucc uccVar = new ucc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (cg0Var.c() != Integer.MAX_VALUE && b(i7, cg0Var, uccVar)) {
                        }
                        if (i6 == cg0Var.a) {
                            if (uccVar.e) {
                                uccVar.e = false;
                            }
                            ((ucc) obj).c(i5 | 3, uccVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((ucc) obj).c((i3 << 3) | 2, cg0Var.h());
                return true;
            }
            cg0Var.B(1);
            ((ucc) obj).c((i3 << 3) | 1, Long.valueOf(cm2Var.k()));
            return true;
        }
        cg0Var.B(0);
        ((ucc) obj).c(i3 << 3, Long.valueOf(cm2Var.n()));
        return true;
    }
}
