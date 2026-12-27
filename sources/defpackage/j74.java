package defpackage;
public final class j74 extends rx1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        eu1 eu1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (eu1Var = this.e0) != null) {
            eu1Var.n2();
            this.e0.postDelayed(new g24(this, (byte) 8), 100L);
        }
    }
}
