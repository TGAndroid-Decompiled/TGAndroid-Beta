package defpackage;

import java.io.IOException;
public final class sfc {
    public static rfc a(Object obj) {
        rx4 rx4Var = (rx4) obj;
        rfc rfcVar = rx4Var.unknownFields;
        if (rfcVar == rfc.f) {
            rfc rfcVar2 = new rfc(0, new int[8], new Object[8], true);
            rx4Var.unknownFields = rfcVar2;
            return rfcVar2;
        }
        return rfcVar;
    }

    public static boolean b(int i, zf0 zf0Var, Object obj) {
        mm2 mm2Var = (mm2) zf0Var.d;
        int i2 = zf0Var.a;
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
                            zf0Var.B(5);
                            ((rfc) obj).c((i3 << 3) | 5, Integer.valueOf(mm2Var.j()));
                            return true;
                        }
                        throw vv5.b();
                    }
                    rfc rfcVar = new rfc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (zf0Var.c() != Integer.MAX_VALUE && b(i7, zf0Var, rfcVar)) {
                        }
                        if (i6 == zf0Var.a) {
                            if (rfcVar.e) {
                                rfcVar.e = false;
                            }
                            ((rfc) obj).c(i5 | 3, rfcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((rfc) obj).c((i3 << 3) | 2, zf0Var.h());
                return true;
            }
            zf0Var.B(1);
            ((rfc) obj).c((i3 << 3) | 1, Long.valueOf(mm2Var.k()));
            return true;
        }
        zf0Var.B(0);
        ((rfc) obj).c(i3 << 3, Long.valueOf(mm2Var.n()));
        return true;
    }
}
