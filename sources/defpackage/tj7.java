package defpackage;
public final class tj7 {
    public final dk7 a;
    public final int b;
    public final int c;
    public final byte d;
    public final tj7 e;
    public final int f;

    public tj7(gk4 gk4Var, dk7 dk7Var, int i, int i2, int i3, tj7 tj7Var, ilf ilfVar) {
        int i4;
        int i5;
        this.a = dk7Var;
        this.b = i;
        dk7 dk7Var2 = dk7.BYTE;
        if (dk7Var != dk7Var2 && tj7Var != null) {
            i4 = tj7Var.c;
        } else {
            i4 = i2;
        }
        this.c = i4;
        this.d = i3;
        this.e = tj7Var;
        boolean z = false;
        if (tj7Var != null) {
            i5 = tj7Var.f;
        } else {
            i5 = 0;
        }
        if ((dk7Var == dk7Var2 && tj7Var == null && i4 != 0) || (tj7Var != null && i4 != tj7Var.c)) {
            z = true;
        }
        int i6 = 4;
        i5 = (tj7Var == null || dk7Var != tj7Var.a || z) ? i5 + dk7Var.a(ilfVar) + 4 : i5;
        int ordinal = dk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        i5 += 13;
                    }
                } else {
                    i5 += ((String) gk4Var.c).substring(i, i3 + i).getBytes(((xu3) gk4Var.d).a[i2].charset()).length << 3;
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
