package defpackage;
public final class m77 implements Runnable {
    public final byte a;
    public final v77 b;

    public m77(v77 v77Var, byte b) {
        this.a = b;
        this.b = v77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v77 v77Var = this.b;
        switch (b) {
            case 0:
                boolean z = v77Var.d0.d.r;
                fu fuVar = v77Var.f;
                if (z) {
                    fuVar.A0(-fuVar.computeVerticalScrollOffset(), 250, jb2.V);
                    return;
                }
                fuVar.A0(fuVar.computeVerticalScrollRange() - (fuVar.computeVerticalScrollExtent() + fuVar.computeVerticalScrollOffset()), 250, jb2.V);
                return;
            default:
                v77Var.g(true, false);
                return;
        }
    }
}
