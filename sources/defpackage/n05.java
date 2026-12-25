package defpackage;
public final class n05 {
    public final gx4 a;
    public final long b;

    public n05(gx4 gx4Var, long j) {
        boolean z;
        boolean z2;
        if (gx4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        tjf.e("format colorInfo must be set", z);
        int i = gx4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        tjf.c(i, "format width must be positive, but is: %s", z2);
        int i2 = gx4Var.B;
        tjf.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = gx4Var;
        this.b = j;
    }
}
