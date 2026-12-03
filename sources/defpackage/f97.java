package defpackage;
public final class f97 implements Runnable {
    public final byte a;
    public final o97 b;

    public f97(o97 o97Var, byte b) {
        this.a = b;
        this.b = o97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o97 o97Var = this.b;
        switch (b) {
            case 0:
                boolean z = o97Var.d0.d.r;
                ru ruVar = o97Var.f;
                if (z) {
                    ruVar.B0(-ruVar.computeVerticalScrollOffset(), 250, pc2.V);
                    return;
                }
                ruVar.B0(ruVar.computeVerticalScrollRange() - (ruVar.computeVerticalScrollExtent() + ruVar.computeVerticalScrollOffset()), 250, pc2.V);
                return;
            default:
                o97Var.g(true, false);
                return;
        }
    }
}
