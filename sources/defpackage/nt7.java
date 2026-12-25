package defpackage;
public final class nt7 {
    public final xt7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final nt7 e;
    public final int f;

    public nt7(tq4 tq4Var, xt7 xt7Var, int i, int i2, int i3, nt7 nt7Var, kyc kycVar) {
        int i4;
        int i5;
        this.a = xt7Var;
        this.b = i;
        xt7 xt7Var2 = xt7.BYTE;
        if (xt7Var != xt7Var2 && nt7Var != null) {
            i4 = nt7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = nt7Var;
        boolean z = false;
        if (nt7Var != null) {
            i5 = nt7Var.f;
        } else {
            i5 = 0;
        }
        if ((xt7Var == xt7Var2 && nt7Var == null && i4 != 0) || (nt7Var != null && i4 != nt7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (nt7Var == null || xt7Var != nt7Var.a || z) ? i5 + xt7Var.a(kycVar) + 4 : i5;
        int ordinal = xt7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) tq4Var.b).substring(i, i3 + i).getBytes(((rz3) tq4Var.c).a[i2].charset()).length << 3;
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
