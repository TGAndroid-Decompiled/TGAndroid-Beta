package defpackage;
public final class q24 extends bw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ns1 ns1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ns1Var = this.a0) != null) {
            ns1Var.h2();
            this.a0.postDelayed(new xx3(this, (byte) 6), 100L);
        }
    }
}
