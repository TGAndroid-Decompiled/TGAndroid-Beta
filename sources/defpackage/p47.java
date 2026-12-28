package defpackage;
public final class p47 implements Runnable {
    public final byte a;
    public final v47 b;
    public final ap8 c;

    public p47(v47 v47Var, ap8 ap8Var, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = ap8Var;
    }

    @Override
    public final void run() {
        cne cneVar;
        byte b = this.a;
        ap8 ap8Var = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.p.J(v47Var.f0(ap8Var));
                c90 c90Var = v47Var.l;
                if (ap8Var.q().a(17)) {
                    cneVar = ap8Var.y0();
                } else {
                    cneVar = cne.a;
                }
                c90Var.I(cneVar);
                return;
            default:
                v47Var.p.J(v47Var.f0(ap8Var));
                return;
        }
    }
}
