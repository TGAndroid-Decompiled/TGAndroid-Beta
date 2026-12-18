package defpackage;
public final class hb4 {
    public final double a;
    public final gb4 b = new gb4(9.0d);
    public final gb4 c = new gb4(3.0d);
    public final gb4 d = new gb4(9.0d);

    public hb4(double d) {
        this.a = d;
    }

    public final double a() {
        gb4 gb4Var = this.c;
        if (gb4Var.c >= 0.001d) {
            return Math.min(gb4Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        gb4 gb4Var = this.d;
        if (gb4Var.c >= 0.001d) {
            return gb4Var.a();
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
