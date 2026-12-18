package defpackage;
public final class gh7 implements Runnable {
    public final byte a;
    public final ph7 b;

    public gh7(ph7 ph7Var, byte b) {
        this.a = b;
        this.b = ph7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ph7 ph7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ph7Var.g0.d.r;
                ev evVar = ph7Var.f;
                if (z) {
                    evVar.D0(-evVar.computeVerticalScrollOffset(), 250, fe2.V);
                    return;
                }
                evVar.D0(evVar.computeVerticalScrollRange() - (evVar.computeVerticalScrollExtent() + evVar.computeVerticalScrollOffset()), 250, fe2.V);
                return;
            default:
                ph7Var.g(true, false);
                return;
        }
    }
}
