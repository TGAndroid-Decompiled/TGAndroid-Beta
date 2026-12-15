package defpackage;
public final class ob7 implements Runnable {
    public final byte a;
    public final xb7 b;

    public ob7(xb7 xb7Var, byte b) {
        this.a = b;
        this.b = xb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xb7 xb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = xb7Var.d0.d.r;
                cv cvVar = xb7Var.f;
                if (z) {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), 250, cd2.V);
                    return;
                }
                cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, cd2.V);
                return;
            default:
                xb7Var.g(true, false);
                return;
        }
    }
}
