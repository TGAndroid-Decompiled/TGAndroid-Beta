package defpackage;
public final class el6 implements vd {
    public final byte a;
    public final ko6 b;

    public el6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.b[ko6Var.a].d();
                ko6Var.z1(true, true);
                return;
            default:
                ko6Var.o0 = true;
                if (ko6Var.a != 0) {
                    ko6Var.L1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
