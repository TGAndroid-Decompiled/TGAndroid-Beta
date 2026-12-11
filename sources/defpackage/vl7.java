package defpackage;
public final class vl7 {
    public final fm7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final vl7 e;
    public final int f;

    public vl7(hl4 hl4Var, fm7 fm7Var, int i, int i2, int i3, vl7 vl7Var, fmc fmcVar) {
        int i4;
        int i5;
        this.a = fm7Var;
        this.b = i;
        fm7 fm7Var2 = fm7.BYTE;
        if (fm7Var != fm7Var2 && vl7Var != null) {
            i4 = vl7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = vl7Var;
        boolean z = false;
        if (vl7Var != null) {
            i5 = vl7Var.f;
        } else {
            i5 = 0;
        }
        if ((fm7Var == fm7Var2 && vl7Var == null && i4 != 0) || (vl7Var != null && i4 != vl7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (vl7Var == null || fm7Var != vl7Var.a || z) ? i5 + fm7Var.a(fmcVar) + 4 : i5;
        int ordinal = fm7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) hl4Var.b).substring(i, i3 + i).getBytes(((hv3) hl4Var.c).a[i2].charset()).length << 3;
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
