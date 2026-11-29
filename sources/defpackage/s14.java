package defpackage;
public final class s14 extends zv1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ns1 ns1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ns1Var = this.a0) != null) {
            ns1Var.j2();
            this.a0.postDelayed(new zw3(this, (byte) 6), 100L);
        }
    }
}
