package defpackage;
public final class h97 implements Runnable {
    public final byte a;
    public final q97 b;

    public h97(q97 q97Var, byte b) {
        this.a = b;
        this.b = q97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q97 q97Var = this.b;
        switch (b) {
            case 0:
                boolean z = q97Var.d0.d.r;
                su suVar = q97Var.f;
                if (z) {
                    suVar.B0(-suVar.computeVerticalScrollOffset(), 250, qc2.V);
                    return;
                }
                suVar.B0(suVar.computeVerticalScrollRange() - (suVar.computeVerticalScrollExtent() + suVar.computeVerticalScrollOffset()), 250, qc2.V);
                return;
            default:
                q97Var.g(true, false);
                return;
        }
    }
}
