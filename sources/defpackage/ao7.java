package defpackage;
public final class ao7 {
    public final ko7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ao7 e;
    public final int f;

    public ao7(sl4 sl4Var, ko7 ko7Var, int i, int i2, int i3, ao7 ao7Var, nrc nrcVar) {
        int i4;
        int i5;
        this.a = ko7Var;
        this.b = i;
        ko7 ko7Var2 = ko7.BYTE;
        if (ko7Var != ko7Var2 && ao7Var != null) {
            i4 = ao7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = ao7Var;
        boolean z = false;
        if (ao7Var != null) {
            i5 = ao7Var.f;
        } else {
            i5 = 0;
        }
        if ((ko7Var == ko7Var2 && ao7Var == null && i4 != 0) || (ao7Var != null && i4 != ao7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (ao7Var == null || ko7Var != ao7Var.a || z) ? i5 + ko7Var.a(nrcVar) + 4 : i5;
        int ordinal = ko7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) sl4Var.b).substring(i, i3 + i).getBytes(((zv3) sl4Var.c).a[i2].charset()).length << 3;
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
