package defpackage;
public final class n74 extends wx1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ju1 ju1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ju1Var = this.e0) != null) {
            ju1Var.n2();
            this.e0.postDelayed(new b24(this, (byte) 10), 100L);
        }
    }
}
