package defpackage;
public final class ji7 {
    public final ti7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final ji7 e;
    public final int f;

    public ji7(bj4 bj4Var, ti7 ti7Var, int i, int i2, int i3, ji7 ji7Var, zgc zgcVar) {
        int i4;
        int i5;
        this.a = ti7Var;
        this.b = i;
        ti7 ti7Var2 = ti7.BYTE;
        if (ti7Var != ti7Var2 && ji7Var != null) {
            i4 = ji7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = ji7Var;
        boolean z = false;
        if (ji7Var != null) {
            i5 = ji7Var.f;
        } else {
            i5 = 0;
        }
        if ((ti7Var == ti7Var2 && ji7Var == null && i4 != 0) || (ji7Var != null && i4 != ji7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (ji7Var == null || ti7Var != ji7Var.a || z) ? i5 + ti7Var.a(zgcVar) + 4 : i5;
        int ordinal = ti7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) bj4Var.b).substring(i, i3 + i).getBytes(((gu3) bj4Var.c).a[i2].charset()).length << 3;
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
