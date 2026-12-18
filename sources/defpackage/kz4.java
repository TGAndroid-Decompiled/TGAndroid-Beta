package defpackage;
public final class kz4 {
    public final ew4 a;
    public final long b;

    public kz4(ew4 ew4Var, long j) {
        boolean z;
        boolean z2;
        if (ew4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        nif.e("format colorInfo must be set", z);
        int i = ew4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.c(i, "format width must be positive, but is: %s", z2);
        int i2 = ew4Var.B;
        nif.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = ew4Var;
        this.b = j;
    }
}
