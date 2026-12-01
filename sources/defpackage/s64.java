package defpackage;
public final class s64 {
    public final double a;
    public final r64 b = new r64(9.0d);
    public final r64 c = new r64(3.0d);
    public final r64 d = new r64(9.0d);

    public s64(double d) {
        this.a = d;
    }

    public final double a() {
        r64 r64Var = this.c;
        if (r64Var.c >= 0.001d) {
            return Math.min(r64Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        r64 r64Var = this.d;
        if (r64Var.c >= 0.001d) {
            return r64Var.a();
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
