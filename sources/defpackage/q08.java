package defpackage;
public final class q08 implements Runnable {
    public final byte a;
    public final u08 b;

    public q08(u08 u08Var, byte b) {
        this.a = b;
        this.b = u08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u08 u08Var = this.b;
        switch (b) {
            case 0:
                if (u08Var.g2) {
                    u08Var.g2 = false;
                    u08Var.Y1.setLoading(false);
                    u08Var.V0();
                    return;
                }
                return;
            case 1:
                if (!u08Var.e2) {
                    u08Var.e2 = true;
                    u08Var.d2 = false;
                    u08Var.c2 = false;
                    u08Var.dismiss();
                    Runnable runnable = u08Var.m2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!u08Var.f2) {
                    u08Var.f2 = true;
                    vc5 vc5Var = u08Var.o2;
                    if (vc5Var != null) {
                        vc5Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                u08Var.U0();
                return;
            default:
                u08Var.dismiss();
                return;
        }
    }
}
