package defpackage;
public final class t74 {
    public final double a;
    public final s74 b = new s74(9.0d);
    public final s74 c = new s74(3.0d);
    public final s74 d = new s74(9.0d);

    public t74(double d) {
        this.a = d;
    }

    public final double a() {
        s74 s74Var = this.c;
        if (s74Var.c >= 0.001d) {
            return Math.min(s74Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        s74 s74Var = this.d;
        if (s74Var.c >= 0.001d) {
            return s74Var.a();
        }
        return 100.0d;
    }

    public final void c(double d, long j) {
        if (j <= 0) {
            return;
        }
        double max = (j * 8.0d) / (Math.max(d, 50.0d) / 1000.0d);
        this.c.b(1.0d, max);
        this.b.b(1.0d, max);
    }
}
