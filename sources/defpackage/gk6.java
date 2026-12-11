package defpackage;
public final class gk6 implements ud {
    public final byte a;
    public final nn6 b;

    public gk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.b[nn6Var.a].d();
                nn6Var.z1(true, true);
                return;
            default:
                nn6Var.o0 = true;
                if (nn6Var.a != 0) {
                    nn6Var.L1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
