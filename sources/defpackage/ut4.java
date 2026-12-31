package defpackage;
public final class ut4 {
    public final qq4 a;
    public final long b;

    public ut4(qq4 qq4Var, long j) {
        boolean z;
        boolean z2;
        if (qq4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        a7i.e("format colorInfo must be set", z);
        int i = qq4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.c(i, "format width must be positive, but is: %s", z2);
        int i2 = qq4Var.B;
        a7i.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = qq4Var;
        this.b = j;
    }
}
