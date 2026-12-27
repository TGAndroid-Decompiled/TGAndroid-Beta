package defpackage;
public final class or3 implements Runnable {
    public final byte a;
    public final yr3 b;

    public or3(yr3 yr3Var, byte b) {
        this.a = b;
        this.b = yr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yr3 yr3Var = this.b;
        switch (b) {
            case 0:
                ep4 ep4Var = yr3Var.E0;
                if (ep4Var != null) {
                    ((fn3) ep4Var).i(false, null, yr3Var.C0, yr3Var.D0);
                    return;
                }
                return;
            default:
                yr3Var.c = vr3.d;
                yr3Var.M.clear();
                int i = yr3Var.J0;
                if (i >= 0 && i < yr3Var.b()) {
                    yr3Var.g(yr3Var.J0);
                }
                yr3Var.P();
                return;
        }
    }
}
