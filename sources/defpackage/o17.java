package defpackage;
public final class o17 implements Runnable {
    public final byte a;
    public final u17 b;
    public final cl8 c;

    public o17(u17 u17Var, cl8 cl8Var, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = cl8Var;
    }

    @Override
    public final void run() {
        cxb cxbVar;
        byte b = this.a;
        cl8 cl8Var = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.p.U(u17Var.f0(cl8Var));
                k70 k70Var = u17Var.l;
                if (cl8Var.q().a(17)) {
                    cxbVar = cl8Var.y0();
                } else {
                    cxbVar = cxb.a;
                }
                k70Var.w(cxbVar);
                return;
            default:
                u17Var.p.U(u17Var.f0(cl8Var));
                return;
        }
    }
}
