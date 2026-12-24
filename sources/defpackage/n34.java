package defpackage;
public final class n34 extends zv1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ps1 ps1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ps1Var = this.b0) != null) {
            ps1Var.h2();
            this.b0.postDelayed(new nz3(this, (byte) 4), 100L);
        }
    }
}
