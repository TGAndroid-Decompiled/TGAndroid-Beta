package defpackage;
public final class v24 extends gw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ts1 ts1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ts1Var = this.a0) != null) {
            ts1Var.g2();
            this.a0.postDelayed(new dy3(this, (byte) 6), 100L);
        }
    }
}
