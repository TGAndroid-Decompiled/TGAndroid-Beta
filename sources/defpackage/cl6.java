package defpackage;
public final class cl6 implements vd {
    public final byte a;
    public final io6 b;

    public cl6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.b[io6Var.a].d();
                io6Var.z1(true, true);
                return;
            default:
                io6Var.o0 = true;
                if (io6Var.a != 0) {
                    io6Var.L1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
