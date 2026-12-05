package defpackage;
public final class s27 implements Runnable {
    public final byte a;
    public final y27 b;
    public final bn8 c;

    public s27(y27 y27Var, bn8 bn8Var, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = bn8Var;
    }

    @Override
    public final void run() {
        nzb nzbVar;
        byte b = this.a;
        bn8 bn8Var = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                y27Var.p.U(y27Var.f0(bn8Var));
                y70 y70Var = y27Var.l;
                if (bn8Var.q().a(17)) {
                    nzbVar = bn8Var.y0();
                } else {
                    nzbVar = nzb.a;
                }
                y70Var.w(nzbVar);
                return;
            default:
                y27Var.p.U(y27Var.f0(bn8Var));
                return;
        }
    }
}
