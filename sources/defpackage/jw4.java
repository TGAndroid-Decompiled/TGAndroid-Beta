package defpackage;
public final class jw4 {
    public final dt4 a;
    public final long b;

    public jw4(dt4 dt4Var, long j) {
        boolean z;
        boolean z2;
        if (dt4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        evh.e("format colorInfo must be set", z);
        int i = dt4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        evh.c(i, "format width must be positive, but is: %s", z2);
        int i2 = dt4Var.B;
        evh.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = dt4Var;
        this.b = j;
    }
}
