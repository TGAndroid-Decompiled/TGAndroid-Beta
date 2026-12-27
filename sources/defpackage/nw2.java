package defpackage;
public final class nw2 extends mw2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final ow2 u(ax2 ax2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        ow2 ow2Var = new ow2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ax2Var, ow2Var);
        return ow2Var;
    }

    public final void v(double d) {
        if (d >= 0.0d) {
            this.g = d;
            return;
        }
        throw new IllegalArgumentException("precision " + d);
    }

    public final void w() {
        this.e = 0.0d;
        this.f = Double.MAX_VALUE;
    }
}
