package defpackage;
public final class i64 extends zw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ot1 ot1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ot1Var = this.d0) != null) {
            ot1Var.j2();
            this.d0.postDelayed(new b24(this, (byte) 5), 100L);
        }
    }
}
