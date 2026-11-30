package defpackage;
public final class gs2 extends fs2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final hs2 u(ts2 ts2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        hs2 hs2Var = new hs2(s(), this.d, this.e, this.f, this.g, this.a);
        q(ts2Var, hs2Var);
        return hs2Var;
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
