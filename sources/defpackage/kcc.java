package defpackage;

import java.io.IOException;
public final class kcc {
    public static jcc a(Object obj) {
        gv4 gv4Var = (gv4) obj;
        jcc jccVar = gv4Var.unknownFields;
        if (jccVar == jcc.f) {
            jcc jccVar2 = new jcc(0, new int[8], new Object[8], true);
            gv4Var.unknownFields = jccVar2;
            return jccVar2;
        }
        return jccVar;
    }

    public static boolean b(int i, cf0 cf0Var, Object obj) {
        el2 el2Var = (el2) cf0Var.d;
        int i2 = cf0Var.a;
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
                            cf0Var.B(5);
                            ((jcc) obj).c((i3 << 3) | 5, Integer.valueOf(el2Var.j()));
                            return true;
                        }
                        throw bt5.b();
                    }
                    jcc jccVar = new jcc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (cf0Var.c() != Integer.MAX_VALUE && b(i7, cf0Var, jccVar)) {
                        }
                        if (i6 == cf0Var.a) {
                            if (jccVar.e) {
                                jccVar.e = false;
                            }
                            ((jcc) obj).c(i5 | 3, jccVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((jcc) obj).c((i3 << 3) | 2, cf0Var.h());
                return true;
            }
            cf0Var.B(1);
            ((jcc) obj).c((i3 << 3) | 1, Long.valueOf(el2Var.k()));
            return true;
        }
        cf0Var.B(0);
        ((jcc) obj).c(i3 << 3, Long.valueOf(el2Var.n()));
        return true;
    }
}
