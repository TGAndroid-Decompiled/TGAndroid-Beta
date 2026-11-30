package defpackage;
public final class u54 {
    public final double a;
    public final t54 b = new t54(9.0d);
    public final t54 c = new t54(3.0d);
    public final t54 d = new t54(9.0d);

    public u54(double d) {
        this.a = d;
    }

    public final double a() {
        t54 t54Var = this.c;
        if (t54Var.c >= 0.001d) {
            return Math.min(t54Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        t54 t54Var = this.d;
        if (t54Var.c >= 0.001d) {
            return t54Var.a();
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
