package defpackage;

import java.io.IOException;
public final class jic {
    public static iic a(Object obj) {
        ly4 ly4Var = (ly4) obj;
        iic iicVar = ly4Var.unknownFields;
        if (iicVar == iic.f) {
            iic iicVar2 = new iic(0, new int[8], new Object[8], true);
            ly4Var.unknownFields = iicVar2;
            return iicVar2;
        }
        return iicVar;
    }

    public static boolean b(int i, kg0 kg0Var, Object obj) {
        vm2 vm2Var = (vm2) kg0Var.d;
        int i2 = kg0Var.a;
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
                            kg0Var.B(5);
                            ((iic) obj).c((i3 << 3) | 5, Integer.valueOf(vm2Var.j()));
                            return true;
                        }
                        throw px5.b();
                    }
                    iic iicVar = new iic(0, new int[8], new Object[8], true);
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 < 100) {
                        while (kg0Var.c() != Integer.MAX_VALUE && b(i7, kg0Var, iicVar)) {
                        }
                        if (i6 == kg0Var.a) {
                            if (iicVar.e) {
                                iicVar.e = false;
                            }
                            ((iic) obj).c(i5 | 3, iicVar);
                            return true;
                        }
                        throw new IOException("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                ((iic) obj).c((i3 << 3) | 2, kg0Var.h());
                return true;
            }
            kg0Var.B(1);
            ((iic) obj).c((i3 << 3) | 1, Long.valueOf(vm2Var.k()));
            return true;
        }
        kg0Var.B(0);
        ((iic) obj).c(i3 << 3, Long.valueOf(vm2Var.n()));
        return true;
    }
}
