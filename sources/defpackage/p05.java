package defpackage;
public final class p05 {
    public final ix4 a;
    public final long b;

    public p05(ix4 ix4Var, long j) {
        boolean z;
        boolean z2;
        if (ix4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        alf.e("format colorInfo must be set", z);
        int i = ix4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.c(i, "format width must be positive, but is: %s", z2);
        int i2 = ix4Var.B;
        alf.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = ix4Var;
        this.b = j;
    }
}
