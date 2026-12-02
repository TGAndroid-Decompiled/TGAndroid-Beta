package defpackage;
public final class k84 implements zb6 {
    public final byte a;
    public final t84 b;

    public k84(t84 t84Var, byte b) {
        this.a = b;
        this.b = t84Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        t84 t84Var = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 2:
                hl8Var.K(t84Var.P);
                return;
            default:
                hl8Var.C(t84Var.R);
                return;
        }
    }
}
