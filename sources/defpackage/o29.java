package defpackage;
public final class o29 implements Runnable {
    public final byte a;
    public final s29 b;

    public o29(s29 s29Var, byte b) {
        this.a = b;
        this.b = s29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s29 s29Var = this.b;
        switch (b) {
            case 0:
                if (!s29Var.T && !s29Var.S) {
                    s29Var.a(1.0f);
                    return;
                }
                return;
            default:
                if (!s29Var.T && !s29Var.S) {
                    yl0.d(s29Var.F, s29Var.h);
                    s29Var.G.d();
                    jzc jzcVar = s29Var.r;
                    o29 o29Var = new o29(s29Var, (byte) 0);
                    dzc dzcVar = jzcVar.E;
                    if (dzcVar != null) {
                        if (dzcVar.b != null) {
                            o29Var.run();
                            return;
                        } else {
                            dzcVar.d = o29Var;
                            return;
                        }
                    }
                    o29Var.run();
                    return;
                }
                return;
        }
    }
}
