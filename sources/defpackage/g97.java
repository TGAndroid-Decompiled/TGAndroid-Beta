package defpackage;
public final class g97 implements Runnable {
    public final byte a;
    public final p97 b;

    public g97(p97 p97Var, byte b) {
        this.a = b;
        this.b = p97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p97 p97Var = this.b;
        switch (b) {
            case 0:
                boolean z = p97Var.d0.d.r;
                ru ruVar = p97Var.f;
                if (z) {
                    ruVar.B0(-ruVar.computeVerticalScrollOffset(), 250, pc2.V);
                    return;
                }
                ruVar.B0(ruVar.computeVerticalScrollRange() - (ruVar.computeVerticalScrollExtent() + ruVar.computeVerticalScrollOffset()), 250, pc2.V);
                return;
            default:
                p97Var.g(true, false);
                return;
        }
    }
}
