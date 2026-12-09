package defpackage;
public final class u74 {
    public final double a;
    public final t74 b = new t74(9.0d);
    public final t74 c = new t74(3.0d);
    public final t74 d = new t74(9.0d);

    public u74(double d) {
        this.a = d;
    }

    public final double a() {
        t74 t74Var = this.c;
        if (t74Var.c >= 0.001d) {
            return Math.min(t74Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        t74 t74Var = this.d;
        if (t74Var.c >= 0.001d) {
            return t74Var.a();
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
