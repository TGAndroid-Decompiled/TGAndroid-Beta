package defpackage;

import java.io.IOException;
public final class smc {
    public static rmc a(Object obj) {
        gz4 gz4Var = (gz4) obj;
        rmc rmcVar = gz4Var.unknownFields;
        if (rmcVar == rmc.f) {
            rmc rmcVar2 = new rmc(0, new int[8], new Object[8], true);
            gz4Var.unknownFields = rmcVar2;
            return rmcVar2;
        }
        return rmcVar;
    }

    public static boolean b(int i, lg0 lg0Var, Object obj) {
        fn2 fn2Var = (fn2) lg0Var.d;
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
                            ((rmc) obj).c((i3 << 3) | 5, Integer.valueOf(fn2Var.j()));
                            return true;
                        }
                        throw zy5.b();
                    }
                    rmc rmcVar = new rmc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (lg0Var.c() != Integer.MAX_VALUE && b(i7, lg0Var, rmcVar)) {
                        }
                        if (i6 == lg0Var.a) {
                            if (rmcVar.e) {
                                rmcVar.e = false;
                            }
                            ((rmc) obj).c(i5 | 3, rmcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((rmc) obj).c((i3 << 3) | 2, lg0Var.h());
                return true;
            }
            lg0Var.B(1);
            ((rmc) obj).c((i3 << 3) | 1, Long.valueOf(fn2Var.k()));
            return true;
        }
        lg0Var.B(0);
        ((rmc) obj).c(i3 << 3, Long.valueOf(fn2Var.n()));
        return true;
    }
}
