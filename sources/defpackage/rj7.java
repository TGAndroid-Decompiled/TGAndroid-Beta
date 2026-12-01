package defpackage;
public final class rj7 {
    public final bk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final rj7 e;
    public final int f;

    public rj7(wj4 wj4Var, bk7 bk7Var, int i, int i2, int i3, rj7 rj7Var, bjc bjcVar) {
        int i4;
        int i5;
        this.a = bk7Var;
        this.b = i;
        bk7 bk7Var2 = bk7.BYTE;
        if (bk7Var != bk7Var2 && rj7Var != null) {
            i4 = rj7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = rj7Var;
        boolean z = false;
        if (rj7Var != null) {
            i5 = rj7Var.f;
        } else {
            i5 = 0;
        }
        if ((bk7Var == bk7Var2 && rj7Var == null && i4 != 0) || (rj7Var != null && i4 != rj7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (rj7Var == null || bk7Var != rj7Var.a || z) ? i5 + bk7Var.a(bjcVar) + 4 : i5;
        int ordinal = bk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) wj4Var.b).substring(i, i3 + i).getBytes(((gu3) wj4Var.c).a[i2].charset()).length << 3;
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
