package defpackage;
public final class k67 implements Runnable {
    public final byte a;
    public final t67 b;

    public k67(t67 t67Var, byte b) {
        this.a = b;
        this.b = t67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t67 t67Var = this.b;
        switch (b) {
            case 0:
                boolean z = t67Var.d0.d.r;
                fu fuVar = t67Var.f;
                if (z) {
                    fuVar.A0(-fuVar.computeVerticalScrollOffset(), 250, ib2.V);
                    return;
                }
                fuVar.A0(fuVar.computeVerticalScrollRange() - (fuVar.computeVerticalScrollExtent() + fuVar.computeVerticalScrollOffset()), 250, ib2.V);
                return;
            default:
                t67Var.g(true, false);
                return;
        }
    }
}
