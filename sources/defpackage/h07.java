package defpackage;
public final class h07 implements Runnable {
    public final byte a;
    public final n07 b;
    public final zi8 c;

    public h07(n07 n07Var, zi8 zi8Var, byte b) {
        this.a = b;
        this.b = n07Var;
        this.c = zi8Var;
    }

    @Override
    public final void run() {
        cvb cvbVar;
        byte b = this.a;
        zi8 zi8Var = this.c;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                n07Var.p.M(n07Var.f0(zi8Var));
                a80 a80Var = n07Var.l;
                if (zi8Var.q().a(17)) {
                    cvbVar = zi8Var.y0();
                } else {
                    cvbVar = cvb.a;
                }
                a80Var.w(cvbVar);
                return;
            default:
                n07Var.p.M(n07Var.f0(zi8Var));
                return;
        }
    }
}
