package defpackage;
public final class nb7 implements Runnable {
    public final byte a;
    public final wb7 b;

    public nb7(wb7 wb7Var, byte b) {
        this.a = b;
        this.b = wb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wb7 wb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = wb7Var.d0.d.r;
                cv cvVar = wb7Var.f;
                if (z) {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), 250, cd2.V);
                    return;
                }
                cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, cd2.V);
                return;
            default:
                wb7Var.g(true, false);
                return;
        }
    }
}
