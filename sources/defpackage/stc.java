package defpackage;

import java.io.IOException;
public final class stc {
    public static rtc a(Object obj) {
        f45 f45Var = (f45) obj;
        rtc rtcVar = f45Var.unknownFields;
        if (rtcVar == rtc.f) {
            rtc rtcVar2 = new rtc(0, new int[8], new Object[8], true);
            f45Var.unknownFields = rtcVar2;
            return rtcVar2;
        }
        return rtcVar;
    }

    public static boolean b(int i, xh0 xh0Var, Object obj) {
        kp2 kp2Var = (kp2) xh0Var.d;
        int i2 = xh0Var.a;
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
                            xh0Var.B(5);
                            ((rtc) obj).c((i3 << 3) | 5, Integer.valueOf(kp2Var.j()));
                            return true;
                        }
                        throw w46.b();
                    }
                    rtc rtcVar = new rtc(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (xh0Var.c() != Integer.MAX_VALUE && b(i7, xh0Var, rtcVar)) {
                        }
                        if (i6 == xh0Var.a) {
                            if (rtcVar.e) {
                                rtcVar.e = false;
                            }
                            ((rtc) obj).c(i5 | 3, rtcVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((rtc) obj).c((i3 << 3) | 2, xh0Var.h());
                return true;
            }
            xh0Var.B(1);
            ((rtc) obj).c((i3 << 3) | 1, Long.valueOf(kp2Var.k()));
            return true;
        }
        xh0Var.B(0);
        ((rtc) obj).c(i3 << 3, Long.valueOf(kp2Var.n()));
        return true;
    }
}
