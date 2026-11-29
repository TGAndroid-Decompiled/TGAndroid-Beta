package defpackage;
public final class p64 {
    public final double a;
    public final o64 b = new o64(9.0d);
    public final o64 c = new o64(3.0d);
    public final o64 d = new o64(9.0d);

    public p64(double d) {
        this.a = d;
    }

    public final double a() {
        o64 o64Var = this.c;
        if (o64Var.c >= 0.001d) {
            return Math.min(o64Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        o64 o64Var = this.d;
        if (o64Var.c >= 0.001d) {
            return o64Var.a();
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
