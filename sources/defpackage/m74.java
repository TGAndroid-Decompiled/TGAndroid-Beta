package defpackage;
public final class m74 implements z96 {
    public final byte a;
    public final v74 b;

    public m74(v74 v74Var, byte b) {
        this.a = b;
        this.b = v74Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        v74 v74Var = this.b;
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 2:
                mi8Var.K(v74Var.P);
                return;
            default:
                mi8Var.C(v74Var.R);
                return;
        }
    }
}
