package defpackage;
public final class kw4 {
    public final et4 a;
    public final long b;

    public kw4(et4 et4Var, long j) {
        boolean z;
        boolean z2;
        if (et4Var.L != null) {
            z = true;
        } else {
            z = false;
        }
        wyh.e("format colorInfo must be set", z);
        int i = et4Var.A;
        if (i > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wyh.c(i, "format width must be positive, but is: %s", z2);
        int i2 = et4Var.B;
        wyh.c(i2, "format height must be positive, but is: %s", i2 > 0);
        this.a = et4Var;
        this.b = j;
    }
}
