package defpackage;
public final class ut2 extends qt2 {
    public float d;

    public final vt2 u(eu2 eu2Var) {
        boolean z;
        float f = this.d;
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        r(z, Float.valueOf(f));
        vt2 vt2Var = new vt2(s(), this.a, this.d);
        q(eu2Var, vt2Var);
        return vt2Var;
    }
}
