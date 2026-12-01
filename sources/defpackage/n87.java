package defpackage;
public final class n87 implements Runnable {
    public final byte a;
    public final w87 b;

    public n87(w87 w87Var, byte b) {
        this.a = b;
        this.b = w87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w87 w87Var = this.b;
        switch (b) {
            case 0:
                boolean z = w87Var.d0.d.r;
                eu euVar = w87Var.f;
                if (z) {
                    euVar.B0(-euVar.computeVerticalScrollOffset(), 250, cc2.V);
                    return;
                }
                euVar.B0(euVar.computeVerticalScrollRange() - (euVar.computeVerticalScrollExtent() + euVar.computeVerticalScrollOffset()), 250, cc2.V);
                return;
            default:
                w87Var.g(true, false);
                return;
        }
    }
}
