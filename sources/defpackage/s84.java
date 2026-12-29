package defpackage;
public final class s84 {
    public final double a;
    public final r84 b = new r84(9.0d);
    public final r84 c = new r84(3.0d);
    public final r84 d = new r84(9.0d);

    public s84(double d) {
        this.a = d;
    }

    public final double a() {
        r84 r84Var = this.c;
        if (r84Var.c >= 0.001d) {
            return Math.min(r84Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        r84 r84Var = this.d;
        if (r84Var.c >= 0.001d) {
            return r84Var.a();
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
