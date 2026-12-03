package defpackage;
public final class kk7 {
    public final uk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final kk7 e;
    public final int f;

    public kk7(pk4 pk4Var, uk7 uk7Var, int i, int i2, int i3, kk7 kk7Var, xjc xjcVar) {
        int i4;
        int i5;
        this.a = uk7Var;
        this.b = i;
        uk7 uk7Var2 = uk7.BYTE;
        if (uk7Var != uk7Var2 && kk7Var != null) {
            i4 = kk7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = kk7Var;
        boolean z = false;
        if (kk7Var != null) {
            i5 = kk7Var.f;
        } else {
            i5 = 0;
        }
        if ((uk7Var == uk7Var2 && kk7Var == null && i4 != 0) || (kk7Var != null && i4 != kk7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (kk7Var == null || uk7Var != kk7Var.a || z) ? i5 + uk7Var.a(xjcVar) + 4 : i5;
        int ordinal = uk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) pk4Var.b).substring(i, i3 + i).getBytes(((zu3) pk4Var.c).a[i2].charset()).length << 3;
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
