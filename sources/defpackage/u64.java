package defpackage;
public final class u64 implements ha6 {
    public final byte a;
    public final d74 b;

    public u64(d74 d74Var, byte b) {
        this.a = b;
        this.b = d74Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        d74 d74Var = this.b;
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 2:
                lj8Var.K(d74Var.P);
                return;
            default:
                lj8Var.C(d74Var.R);
                return;
        }
    }
}
