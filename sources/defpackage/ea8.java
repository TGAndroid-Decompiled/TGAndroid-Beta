package defpackage;
public final class ea8 implements Runnable {
    public final byte a;
    public final oa8 b;

    public ea8(oa8 oa8Var, byte b) {
        this.a = b;
        this.b = oa8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oa8 oa8Var = this.b;
        switch (b) {
            case 0:
                ua8 ua8Var = oa8Var.x;
                pa8 pa8Var = ua8Var.G1;
                if (pa8Var != null) {
                    khb khbVar = ((bhb) pa8Var).d;
                    khbVar.Z0 = false;
                    khbVar.U();
                }
                ua8Var.c1(false);
                ua8Var.X2 = true;
                ua8Var.A0.E(true);
                return;
            case 1:
                ua8 ua8Var2 = oa8Var.x;
                ua8Var2.J3 = true;
                ua8Var2.setActive(false);
                return;
            case 2:
                ua8 ua8Var3 = oa8Var.x;
                ua8Var3.J3 = true;
                ua8Var3.setActive(false);
                return;
            default:
                ((bhb) oa8Var.x.G1).g(false);
                return;
        }
    }
}
