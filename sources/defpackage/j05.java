package defpackage;
public final class j05 {
    public final cx4 a;
    public final long b;

    public j05(cx4 cx4Var, long j) {
        boolean z;
        boolean z2;
        if (cx4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        i4h.e("format colorInfo must be set", z);
        int i = cx4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        i4h.c(i, "format width must be positive, but is: %s", z2);
        int i2 = cx4Var.B;
        i4h.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = cx4Var;
        this.b = j;
    }
}
