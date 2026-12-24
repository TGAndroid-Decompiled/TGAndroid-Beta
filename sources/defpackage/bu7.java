package defpackage;
public final class bu7 {
    public final lu7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final bu7 e;
    public final int f;

    public bu7(vq4 vq4Var, lu7 lu7Var, int i, int i2, int i3, bu7 bu7Var, vzc vzcVar) {
        int i4;
        int i5;
        this.a = lu7Var;
        this.b = i;
        lu7 lu7Var2 = lu7.BYTE;
        if (lu7Var != lu7Var2 && bu7Var != null) {
            i4 = bu7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = bu7Var;
        boolean z = false;
        if (bu7Var != null) {
            i5 = bu7Var.f;
        } else {
            i5 = 0;
        }
        if ((lu7Var == lu7Var2 && bu7Var == null && i4 != 0) || (bu7Var != null && i4 != bu7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (bu7Var == null || lu7Var != bu7Var.a || z) ? i5 + lu7Var.a(vzcVar) + 4 : i5;
        int ordinal = lu7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) vq4Var.b).substring(i, i3 + i).getBytes(((tz3) vq4Var.c).a[i2].charset()).length << 3;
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
