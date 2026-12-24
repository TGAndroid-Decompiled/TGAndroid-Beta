package defpackage;
public final class p74 extends yx1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        lu1 lu1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (lu1Var = this.e0) != null) {
            lu1Var.n2();
            this.e0.postDelayed(new j24(this, (byte) 9), 100L);
        }
    }
}
