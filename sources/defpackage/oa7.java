package defpackage;
public final class oa7 implements Runnable {
    public final byte a;
    public final ya7 b;

    public oa7(ya7 ya7Var, byte b) {
        this.a = b;
        this.b = ya7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ya7 ya7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ya7Var.d0.d.r;
                bv bvVar = ya7Var.f;
                if (z) {
                    bvVar.B0(-bvVar.computeVerticalScrollOffset(), 250, xc2.V);
                    return;
                }
                bvVar.B0(bvVar.computeVerticalScrollRange() - (bvVar.computeVerticalScrollExtent() + bvVar.computeVerticalScrollOffset()), 250, xc2.V);
                return;
            default:
                ya7Var.g(true, false);
                return;
        }
    }
}
