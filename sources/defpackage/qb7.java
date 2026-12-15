package defpackage;
public final class qb7 implements Runnable {
    public final byte a;
    public final zb7 b;

    public qb7(zb7 zb7Var, byte b) {
        this.a = b;
        this.b = zb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zb7 zb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = zb7Var.d0.d.r;
                cv cvVar = zb7Var.f;
                if (z) {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), 250, cd2.V);
                    return;
                }
                cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), 250, cd2.V);
                return;
            default:
                zb7Var.g(true, false);
                return;
        }
    }
}
