package defpackage;
public final class l84 implements ac6 {
    public final byte a;
    public final u84 b;

    public l84(u84 u84Var, byte b) {
        this.a = b;
        this.b = u84Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        u84 u84Var = this.b;
        hl8 hl8Var = (hl8) obj;
        switch (b) {
            case 2:
                hl8Var.K(u84Var.P);
                return;
            default:
                hl8Var.C(u84Var.R);
                return;
        }
    }
}
