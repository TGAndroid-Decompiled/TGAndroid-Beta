package defpackage;

import java.io.IOException;
public final class dkc {
    public static ckc a(Object obj) {
        cz4 cz4Var = (cz4) obj;
        ckc ckcVar = cz4Var.unknownFields;
        if (ckcVar == ckc.f) {
            ckc ckcVar2 = new ckc(0, new int[8], new Object[8], true);
            cz4Var.unknownFields = ckcVar2;
            return ckcVar2;
        }
        return ckcVar;
    }

    public static boolean b(int i, lg0 lg0Var, Object obj) {
        hn2 hn2Var = (hn2) lg0Var.d;
        int i2 = lg0Var.a;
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
                            lg0Var.B(5);
                            ((ckc) obj).c((i3 << 3) | 5, Integer.valueOf(hn2Var.j()));
                            return true;
                        }
                        throw oy5.b();
                    }
                    ckc ckcVar = new ckc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, ckcVar)) {
                        }
                        if (i6 == lg0Var.a) {
                            if (ckcVar.e) {
                                ckcVar.e = false;
                            }
                            ((ckc) obj).c(i5 | 3, ckcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((ckc) obj).c((i3 << 3) | 2, lg0Var.h());
                return true;
            }
            lg0Var.B(1);
            ((ckc) obj).c((i3 << 3) | 1, Long.valueOf(hn2Var.k()));
            return true;
        }
        lg0Var.B(0);
        ((ckc) obj).c(i3 << 3, Long.valueOf(hn2Var.n()));
        return true;
    }
}
