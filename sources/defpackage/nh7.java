package defpackage;
public final class nh7 {
    public final xh7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final nh7 e;
    public final int f;

    public nh7(si4 si4Var, xh7 xh7Var, int i, int i2, int i3, nh7 nh7Var, ogc ogcVar) {
        int i4;
        int i5;
        this.a = xh7Var;
        this.b = i;
        xh7 xh7Var2 = xh7.BYTE;
        if (xh7Var != xh7Var2 && nh7Var != null) {
            i4 = nh7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = nh7Var;
        boolean z = false;
        if (nh7Var != null) {
            i5 = nh7Var.f;
        } else {
            i5 = 0;
        }
        if ((xh7Var == xh7Var2 && nh7Var == null && i4 != 0) || (nh7Var != null && i4 != nh7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (nh7Var == null || xh7Var != nh7Var.a || z) ? i5 + xh7Var.a(ogcVar) + 4 : i5;
        int ordinal = xh7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) si4Var.b).substring(i, i3 + i).getBytes(((ht3) si4Var.c).a[i2].charset()).length << 3;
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
