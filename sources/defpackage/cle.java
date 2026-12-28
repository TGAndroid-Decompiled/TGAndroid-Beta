package defpackage;
public final class cle extends ple {
    public final yv1 p2;
    public final boolean q2;

    public cle(Object obj, yv1 yv1Var, boolean z) {
        super(obj, null, true);
        this.p2 = yv1Var;
        this.q2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        wv1 wv1Var = this.p2.Na;
        wv1Var.s(wv1Var.f, wv1Var.g, false, Boolean.valueOf(this.q2), false);
    }
}
