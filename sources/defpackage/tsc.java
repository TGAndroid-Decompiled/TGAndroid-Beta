package defpackage;

import java.io.IOException;
public final class tsc {
    public static ssc a(Object obj) {
        d35 d35Var = (d35) obj;
        ssc sscVar = d35Var.unknownFields;
        if (sscVar == ssc.f) {
            ssc sscVar2 = new ssc(0, new int[8], new Object[8], true);
            d35Var.unknownFields = sscVar2;
            return sscVar2;
        }
        return sscVar;
    }

    public static boolean b(int i, wg0 wg0Var, Object obj) {
        ko2 ko2Var = (ko2) wg0Var.d;
        int i2 = wg0Var.a;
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
                            wg0Var.B(5);
                            ((ssc) obj).c((i3 << 3) | 5, Integer.valueOf(ko2Var.j()));
                            return true;
                        }
                        throw r36.b();
                    }
                    ssc sscVar = new ssc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (wg0Var.c() != Integer.MAX_VALUE && b(i7, wg0Var, sscVar)) {
                        }
                        if (i6 == wg0Var.a) {
                            if (sscVar.e) {
                                sscVar.e = false;
                            }
                            ((ssc) obj).c(i5 | 3, sscVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((ssc) obj).c((i3 << 3) | 2, wg0Var.h());
                return true;
            }
            wg0Var.B(1);
            ((ssc) obj).c((i3 << 3) | 1, Long.valueOf(ko2Var.k()));
            return true;
        }
        wg0Var.B(0);
        ((ssc) obj).c(i3 << 3, Long.valueOf(ko2Var.n()));
        return true;
    }
}
