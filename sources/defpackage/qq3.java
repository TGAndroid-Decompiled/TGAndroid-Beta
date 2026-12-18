package defpackage;
public final class qq3 implements Runnable {
    public final byte a;
    public final ar3 b;

    public qq3(ar3 ar3Var, byte b) {
        this.a = b;
        this.b = ar3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ar3 ar3Var = this.b;
        switch (b) {
            case 0:
                fo4 fo4Var = ar3Var.E0;
                if (fo4Var != null) {
                    ((hm3) fo4Var).i(false, null, ar3Var.C0, ar3Var.D0);
                    return;
                }
                return;
            default:
                ar3Var.c = xq3.d;
                ar3Var.M.clear();
                int i = ar3Var.J0;
                if (i >= 0 && i < ar3Var.b()) {
                    ar3Var.g(ar3Var.J0);
                }
                ar3Var.P();
                return;
        }
    }
}
