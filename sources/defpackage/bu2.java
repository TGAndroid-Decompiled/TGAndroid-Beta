package defpackage;
public final class bu2 extends xt2 {
    public float d;

    public final cu2 u(bl2 bl2Var) {
        boolean z;
        float f = this.d;
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        r(z, Float.valueOf(f));
        cu2 cu2Var = new cu2(s(), this.a, this.d);
        q(bl2Var, cu2Var);
        return cu2Var;
    }
}
