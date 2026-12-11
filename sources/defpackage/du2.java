package defpackage;
public final class du2 extends zt2 {
    public float d;

    public final eu2 u(nu2 nu2Var) {
        boolean z;
        float f = this.d;
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        r(z, Float.valueOf(f));
        eu2 eu2Var = new eu2(s(), this.a, this.d);
        q(nu2Var, eu2Var);
        return eu2Var;
    }
}
