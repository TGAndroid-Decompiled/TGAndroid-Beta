package defpackage;
public final class u94 implements we6 {
    public final byte a;
    public final ea4 b;

    public u94(ea4 ea4Var, byte b) {
        this.a = b;
        this.b = ea4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ea4 ea4Var = this.b;
        no8 no8Var = (no8) obj;
        switch (b) {
            case 2:
                no8Var.L(ea4Var.P);
                return;
            default:
                no8Var.D(ea4Var.R);
                return;
        }
    }
}
