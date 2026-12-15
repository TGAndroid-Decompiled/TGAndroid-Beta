package defpackage;
public final class i94 implements ue6 {
    public final byte a;
    public final r94 b;

    public i94(r94 r94Var, byte b) {
        this.a = b;
        this.b = r94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        r94 r94Var = this.b;
        yo8 yo8Var = (yo8) obj;
        switch (b) {
            case 2:
                yo8Var.K(r94Var.P);
                return;
            default:
                yo8Var.C(r94Var.R);
                return;
        }
    }
}
