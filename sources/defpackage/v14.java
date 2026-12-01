package defpackage;
public final class v14 extends ov1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        as1 as1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (as1Var = this.a0) != null) {
            as1Var.h2();
            this.a0.postDelayed(new zw3(this, (byte) 7), 100L);
        }
    }
}
