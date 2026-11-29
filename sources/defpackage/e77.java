package defpackage;
public final class e77 implements Runnable {
    public final byte a;
    public final n77 b;

    public e77(n77 n77Var, byte b) {
        this.a = b;
        this.b = n77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n77 n77Var = this.b;
        switch (b) {
            case 0:
                boolean z = n77Var.d0.d.r;
                fv fvVar = n77Var.f;
                if (z) {
                    fvVar.z0(-fvVar.computeVerticalScrollOffset(), 250, fc2.V);
                    return;
                }
                fvVar.z0(fvVar.computeVerticalScrollRange() - (fvVar.computeVerticalScrollExtent() + fvVar.computeVerticalScrollOffset()), 250, fc2.V);
                return;
            default:
                n77Var.g(true, false);
                return;
        }
    }
}
