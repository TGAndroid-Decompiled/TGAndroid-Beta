package defpackage;
public final class oc7 implements Runnable {
    public final byte a;
    public final wc7 b;

    public oc7(wc7 wc7Var, byte b) {
        this.a = b;
        this.b = wc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wc7 wc7Var = this.b;
        switch (b) {
            case 0:
                boolean z = wc7Var.g0.d.r;
                ov ovVar = wc7Var.f;
                if (z) {
                    ovVar.D0(-ovVar.computeVerticalScrollOffset(), 250, rc2.V);
                    return;
                }
                ovVar.D0(ovVar.computeVerticalScrollRange() - (ovVar.computeVerticalScrollExtent() + ovVar.computeVerticalScrollOffset()), 250, rc2.V);
                return;
            default:
                wc7Var.g(true, false);
                return;
        }
    }
}
