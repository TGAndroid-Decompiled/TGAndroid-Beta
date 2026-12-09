package defpackage;
public final class bu2 extends au2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final cu2 u(ou2 ou2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        cu2 cu2Var = new cu2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ou2Var, cu2Var);
        return cu2Var;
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
