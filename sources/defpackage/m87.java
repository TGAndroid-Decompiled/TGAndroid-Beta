package defpackage;
public final class m87 implements Runnable {
    public final byte a;
    public final v87 b;

    public m87(v87 v87Var, byte b) {
        this.a = b;
        this.b = v87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                boolean z = v87Var.d0.d.r;
                eu euVar = v87Var.f;
                if (z) {
                    euVar.B0(-euVar.computeVerticalScrollOffset(), 250, cc2.V);
                    return;
                }
                euVar.B0(euVar.computeVerticalScrollRange() - (euVar.computeVerticalScrollExtent() + euVar.computeVerticalScrollOffset()), 250, cc2.V);
                return;
            default:
                v87Var.g(true, false);
                return;
        }
    }
}
