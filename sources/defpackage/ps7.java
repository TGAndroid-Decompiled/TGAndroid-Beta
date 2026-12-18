package defpackage;
public final class ps7 {
    public final zs7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ps7 e;
    public final int f;

    public ps7(pp4 pp4Var, zs7 zs7Var, int i, int i2, int i3, ps7 ps7Var, jxc jxcVar) {
        int i4;
        int i5;
        this.a = zs7Var;
        this.b = i;
        zs7 zs7Var2 = zs7.BYTE;
        if (zs7Var != zs7Var2 && ps7Var != null) {
            i4 = ps7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = ps7Var;
        boolean z = false;
        if (ps7Var != null) {
            i5 = ps7Var.f;
        } else {
            i5 = 0;
        }
        if ((zs7Var == zs7Var2 && ps7Var == null && i4 != 0) || (ps7Var != null && i4 != ps7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (ps7Var == null || zs7Var != ps7Var.a || z) ? i5 + zs7Var.a(jxcVar) + 4 : i5;
        int ordinal = zs7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) pp4Var.b).substring(i, i3 + i).getBytes(((ly3) pp4Var.c).a[i2].charset()).length << 3;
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
