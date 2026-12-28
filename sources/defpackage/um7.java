package defpackage;
public final class um7 {
    public final en7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final um7 e;
    public final int f;

    public um7(sm4 sm4Var, en7 en7Var, int i, int i2, int i3, um7 um7Var, l9f l9fVar) {
        int i4;
        int i5;
        this.a = en7Var;
        this.b = i;
        en7 en7Var2 = en7.BYTE;
        if (en7Var != en7Var2 && um7Var != null) {
            i4 = um7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = um7Var;
        boolean z = false;
        if (um7Var != null) {
            i5 = um7Var.f;
        } else {
            i5 = 0;
        }
        if ((en7Var == en7Var2 && um7Var == null && i4 != 0) || (um7Var != null && i4 != um7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (um7Var == null || en7Var != um7Var.a || z) ? i5 + en7Var.a(l9fVar) + 4 : i5;
        int ordinal = en7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) sm4Var.c).substring(i, i3 + i).getBytes(((mw3) sm4Var.d).a[i2].charset()).length << 3;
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
