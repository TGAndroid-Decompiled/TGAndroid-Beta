package defpackage;
public final class ct2 extends bt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final dt2 u(pt2 pt2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        dt2 dt2Var = new dt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(pt2Var, dt2Var);
        return dt2Var;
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
