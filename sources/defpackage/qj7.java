package defpackage;
public final class qj7 {
    public final ak7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final qj7 e;
    public final int f;

    public qj7(wj4 wj4Var, ak7 ak7Var, int i, int i2, int i3, qj7 qj7Var, yic yicVar) {
        int i4;
        int i5;
        this.a = ak7Var;
        this.b = i;
        ak7 ak7Var2 = ak7.BYTE;
        if (ak7Var != ak7Var2 && qj7Var != null) {
            i4 = qj7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = qj7Var;
        boolean z = false;
        if (qj7Var != null) {
            i5 = qj7Var.f;
        } else {
            i5 = 0;
        }
        if ((ak7Var == ak7Var2 && qj7Var == null && i4 != 0) || (qj7Var != null && i4 != qj7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (qj7Var == null || ak7Var != qj7Var.a || z) ? i5 + ak7Var.a(yicVar) + 4 : i5;
        int ordinal = ak7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) wj4Var.b).substring(i, i3 + i).getBytes(((fu3) wj4Var.c).a[i2].charset()).length << 3;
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
