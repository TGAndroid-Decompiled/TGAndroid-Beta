package defpackage;
public final class cb7 implements Runnable {
    public final byte a;
    public final lb7 b;

    public cb7(lb7 lb7Var, byte b) {
        this.a = b;
        this.b = lb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = lb7Var.d0.d.r;
                cv cvVar = lb7Var.f;
                if (z) {
                    cvVar.B0(-cvVar.computeVerticalScrollOffset(), 250, zc2.V);
                    return;
                }
                cvVar.B0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, zc2.V);
                return;
            default:
                lb7Var.g(true, false);
                return;
        }
    }
}
