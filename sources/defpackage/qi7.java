package defpackage;
public final class qi7 {
    public final aj7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final qi7 e;
    public final int f;

    public qi7(zi4 zi4Var, aj7 aj7Var, int i, int i2, int i3, qi7 qi7Var, whc whcVar) {
        int i4;
        int i5;
        this.a = aj7Var;
        this.b = i;
        aj7 aj7Var2 = aj7.BYTE;
        if (aj7Var != aj7Var2 && qi7Var != null) {
            i4 = qi7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = qi7Var;
        boolean z = false;
        if (qi7Var != null) {
            i5 = qi7Var.f;
        } else {
            i5 = 0;
        }
        if ((aj7Var == aj7Var2 && qi7Var == null && i4 != 0) || (qi7Var != null && i4 != qi7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (qi7Var == null || aj7Var != qi7Var.a || z) ? i5 + aj7Var.a(whcVar) + 4 : i5;
        int ordinal = aj7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) zi4Var.b).substring(i, i3 + i).getBytes(((lt3) zi4Var.c).a[i2].charset()).length << 3;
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
