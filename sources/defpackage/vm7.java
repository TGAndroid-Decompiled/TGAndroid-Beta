package defpackage;
public final class vm7 {
    public final fn7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final vm7 e;
    public final int f;

    public vm7(vl4 vl4Var, fn7 fn7Var, int i, int i2, int i3, vm7 vm7Var, foc focVar) {
        int i4;
        int i5;
        this.a = fn7Var;
        this.b = i;
        fn7 fn7Var2 = fn7.BYTE;
        if (fn7Var != fn7Var2 && vm7Var != null) {
            i4 = vm7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = vm7Var;
        boolean z = false;
        if (vm7Var != null) {
            i5 = vm7Var.f;
        } else {
            i5 = 0;
        }
        if ((fn7Var == fn7Var2 && vm7Var == null && i4 != 0) || (vm7Var != null && i4 != vm7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (vm7Var == null || fn7Var != vm7Var.a || z) ? i5 + fn7Var.a(focVar) + 4 : i5;
        int ordinal = fn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) vl4Var.b).substring(i, i3 + i).getBytes(((xv3) vl4Var.c).a[i2].charset()).length << 3;
                    if (z) {
                        i5 += 12;
                    }
                }
            } else {
                i5 += i3 != 1 ? 11 : 6;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i6 = 7;
                } else {
                    i6 = 10;
                }
            }
            i5 += i6;
        }
        this.f = i5;
    }
}
