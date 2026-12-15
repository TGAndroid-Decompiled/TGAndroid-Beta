package defpackage;
public final class o34 extends gw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ws1 ws1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ws1Var = this.a0) != null) {
            ws1Var.g2();
            this.a0.postDelayed(new wy3(this, (byte) 6), 100L);
        }
    }
}
