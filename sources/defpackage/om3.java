package defpackage;
public final class om3 implements Runnable {
    public final byte a;
    public final ym3 b;

    public om3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                qi4 qi4Var = ym3Var.B0;
                if (qi4Var != null) {
                    ((di3) qi4Var).i(false, null, ym3Var.z0, ym3Var.A0);
                    return;
                }
                return;
            default:
                ym3Var.c = vm3.d;
                ym3Var.J.clear();
                int i = ym3Var.G0;
                if (i >= 0 && i < ym3Var.b()) {
                    ym3Var.g(ym3Var.G0);
                }
                ym3Var.P();
                return;
        }
    }
}
