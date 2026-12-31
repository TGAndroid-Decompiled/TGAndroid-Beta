package defpackage;
public final class js2 extends is2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final ks2 u(oh2 oh2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        ks2 ks2Var = new ks2(s(), this.d, this.e, this.f, this.g, this.a);
        q(oh2Var, ks2Var);
        return ks2Var;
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
