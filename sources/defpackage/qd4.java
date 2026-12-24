package defpackage;
public final class qd4 implements hl6 {
    public final byte a;
    public final ae4 b;

    public qd4(ae4 ae4Var, byte b) {
        this.a = b;
        this.b = ae4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        ae4 ae4Var = this.b;
        cx8 cx8Var = (cx8) obj;
        switch (b) {
            case 2:
                cx8Var.L(ae4Var.P);
                return;
            default:
                cx8Var.D(ae4Var.R);
                return;
        }
    }
}
