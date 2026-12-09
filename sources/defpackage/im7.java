package defpackage;
public final class im7 {
    public final sm7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final im7 e;
    public final int f;

    public im7(hl4 hl4Var, sm7 sm7Var, int i, int i2, int i3, im7 im7Var, omc omcVar) {
        int i4;
        int i5;
        this.a = sm7Var;
        this.b = i;
        sm7 sm7Var2 = sm7.BYTE;
        if (sm7Var != sm7Var2 && im7Var != null) {
            i4 = im7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = im7Var;
        boolean z = false;
        if (im7Var != null) {
            i5 = im7Var.f;
        } else {
            i5 = 0;
        }
        if ((sm7Var == sm7Var2 && im7Var == null && i4 != 0) || (im7Var != null && i4 != im7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (im7Var == null || sm7Var != im7Var.a || z) ? i5 + sm7Var.a(omcVar) + 4 : i5;
        int ordinal = sm7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) hl4Var.b).substring(i, i3 + i).getBytes(((jv3) hl4Var.c).a[i2].charset()).length << 3;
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
