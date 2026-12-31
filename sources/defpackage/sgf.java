package defpackage;

import java.io.IOException;
public final class sgf {
    public static rgf a(Object obj) {
        mx4 mx4Var = (mx4) obj;
        rgf rgfVar = mx4Var.unknownFields;
        if (rgfVar == rgf.f) {
            rgf rgfVar2 = new rgf(0, new int[8], new Object[8], true);
            mx4Var.unknownFields = rgfVar2;
            return rgfVar2;
        }
        return rgfVar;
    }

    public static boolean b(int i, vg0 vg0Var, Object obj) {
        dl2 dl2Var = (dl2) vg0Var.d;
        int i2 = vg0Var.a;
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
                            vg0Var.B(5);
                            ((rgf) obj).c((i3 << 3) | 5, Integer.valueOf(dl2Var.j()));
                            return true;
                        }
                        throw sv5.b();
                    }
                    rgf rgfVar = new rgf(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (vg0Var.c() != Integer.MAX_VALUE && b(i7, vg0Var, rgfVar)) {
                        }
                        if (i6 == vg0Var.a) {
                            if (rgfVar.e) {
                                rgfVar.e = false;
                            }
                            ((rgf) obj).c(i5 | 3, rgfVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((rgf) obj).c((i3 << 3) | 2, vg0Var.h());
                return true;
            }
            vg0Var.B(1);
            ((rgf) obj).c((i3 << 3) | 1, Long.valueOf(dl2Var.k()));
            return true;
        }
        vg0Var.B(0);
        ((rgf) obj).c(i3 << 3, Long.valueOf(dl2Var.n()));
        return true;
    }
}
