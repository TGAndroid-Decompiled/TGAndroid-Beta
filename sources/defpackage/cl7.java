package defpackage;
public final class cl7 {
    public final ml7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final cl7 e;
    public final int f;

    public cl7(dl4 dl4Var, ml7 ml7Var, int i, int i2, int i3, cl7 cl7Var, ulc ulcVar) {
        int i4;
        int i5;
        this.a = ml7Var;
        this.b = i;
        ml7 ml7Var2 = ml7.BYTE;
        if (ml7Var != ml7Var2 && cl7Var != null) {
            i4 = cl7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = cl7Var;
        boolean z = false;
        if (cl7Var != null) {
            i5 = cl7Var.f;
        } else {
            i5 = 0;
        }
        if ((ml7Var == ml7Var2 && cl7Var == null && i4 != 0) || (cl7Var != null && i4 != cl7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (cl7Var == null || ml7Var != cl7Var.a || z) ? i5 + ml7Var.a(ulcVar) + 4 : i5;
        int ordinal = ml7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) dl4Var.b).substring(i, i3 + i).getBytes(((fv3) dl4Var.c).a[i2].charset()).length << 3;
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
