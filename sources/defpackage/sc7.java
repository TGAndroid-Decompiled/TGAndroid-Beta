package defpackage;
public final class sc7 implements Runnable {
    public final byte a;
    public final bd7 b;

    public sc7(bd7 bd7Var, byte b) {
        this.a = b;
        this.b = bd7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                boolean z = bd7Var.d0.d.r;
                cv cvVar = bd7Var.f;
                if (z) {
                    cvVar.D0(-cvVar.computeVerticalScrollOffset(), 250, bd2.V);
                    return;
                }
                cvVar.D0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, bd2.V);
                return;
            default:
                bd7Var.g(true, false);
                return;
        }
    }
}
