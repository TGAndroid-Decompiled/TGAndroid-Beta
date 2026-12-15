package defpackage;
public final class sm7 {
    public final cn7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final sm7 e;
    public final int f;

    public sm7(tl4 tl4Var, cn7 cn7Var, int i, int i2, int i3, sm7 sm7Var, ync yncVar) {
        int i4;
        int i5;
        this.a = cn7Var;
        this.b = i;
        cn7 cn7Var2 = cn7.BYTE;
        if (cn7Var != cn7Var2 && sm7Var != null) {
            i4 = sm7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = sm7Var;
        boolean z = false;
        if (sm7Var != null) {
            i5 = sm7Var.f;
        } else {
            i5 = 0;
        }
        if ((cn7Var == cn7Var2 && sm7Var == null && i4 != 0) || (sm7Var != null && i4 != sm7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (sm7Var == null || cn7Var != sm7Var.a || z) ? i5 + cn7Var.a(yncVar) + 4 : i5;
        int ordinal = cn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) tl4Var.b).substring(i, i3 + i).getBytes(((vv3) tl4Var.c).a[i2].charset()).length << 3;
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
