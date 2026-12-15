package defpackage;

import java.io.IOException;
public final class sjc {
    public static rjc a(Object obj) {
        xy4 xy4Var = (xy4) obj;
        rjc rjcVar = xy4Var.unknownFields;
        if (rjcVar == rjc.f) {
            rjc rjcVar2 = new rjc(0, new int[8], new Object[8], true);
            xy4Var.unknownFields = rjcVar2;
            return rjcVar2;
        }
        return rjcVar;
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
                            ((rjc) obj).c((i3 << 3) | 5, Integer.valueOf(hn2Var.j()));
                            return true;
                        }
                        throw jy5.b();
                    }
                    rjc rjcVar = new rjc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, rjcVar)) {
                        }
                        if (i6 == lg0Var.a) {
                            if (rjcVar.e) {
                                rjcVar.e = false;
                            }
                            ((rjc) obj).c(i5 | 3, rjcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((rjc) obj).c((i3 << 3) | 2, lg0Var.h());
                return true;
            }
            lg0Var.B(1);
            ((rjc) obj).c((i3 << 3) | 1, Long.valueOf(hn2Var.k()));
            return true;
        }
        lg0Var.B(0);
        ((rjc) obj).c(i3 << 3, Long.valueOf(hn2Var.n()));
        return true;
    }
}
