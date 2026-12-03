package defpackage;
public final class r24 extends cw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        os1 os1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (os1Var = this.a0) != null) {
            os1Var.g2();
            this.a0.postDelayed(new yx3(this, (byte) 6), 100L);
        }
    }
}
