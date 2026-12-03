package defpackage;
public final class st2 extends rt2 {
    public double d;
    public double e;
    public double f;
    public double g;

    public final tt2 u(fu2 fu2Var) {
        boolean z;
        double d = this.d;
        if (d >= this.e && d <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Double.valueOf(d));
        tt2 tt2Var = new tt2(s(), this.d, this.e, this.f, this.g, this.a);
        q(fu2Var, tt2Var);
        return tt2Var;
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
