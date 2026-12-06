package defpackage;
public final class q74 {
    public final double a;
    public final p74 b = new p74(9.0d);
    public final p74 c = new p74(3.0d);
    public final p74 d = new p74(9.0d);

    public q74(double d) {
        this.a = d;
    }

    public final double a() {
        p74 p74Var = this.c;
        if (p74Var.c >= 0.001d) {
            return Math.min(p74Var.a(), this.b.a());
        }
        return this.a;
    }

    public final double b() {
        p74 p74Var = this.d;
        if (p74Var.c >= 0.001d) {
            return p74Var.a();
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
