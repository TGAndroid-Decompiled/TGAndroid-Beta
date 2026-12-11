package defpackage;
public final class rk3 extends pa6 {
    public final zl3 I;
    public final sk3 J;

    public rk3(sk3 sk3Var, zl3 zl3Var) {
        this.J = sk3Var;
        this.I = zl3Var;
    }

    @Override
    public final int Q0() {
        zl3 zl3Var = this.I;
        if (zl3Var.s == 0 && this.J.a0.y3() && zl3Var.w == 2) {
            return 1;
        }
        return 0;
    }
}
