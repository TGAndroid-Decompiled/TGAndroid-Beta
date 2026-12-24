package defpackage;
public final class ku2 extends ju2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final lu2 u(wu2 wu2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        lu2 lu2Var = new lu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(wu2Var, lu2Var);
        return lu2Var;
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
