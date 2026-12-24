package defpackage;
public final class ri7 implements Runnable {
    public final byte a;
    public final aj7 b;

    public ri7(aj7 aj7Var, byte b) {
        this.a = b;
        this.b = aj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aj7 aj7Var = this.b;
        switch (b) {
            case 0:
                boolean z = aj7Var.g0.d.r;
                ew ewVar = aj7Var.f;
                if (z) {
                    ewVar.D0(-ewVar.computeVerticalScrollOffset(), 250, gf2.V);
                    return;
                }
                ewVar.D0(ewVar.computeVerticalScrollRange() - (ewVar.computeVerticalScrollExtent() + ewVar.computeVerticalScrollOffset()), 250, gf2.V);
                return;
            default:
                aj7Var.g(true, false);
                return;
        }
    }
}
