package defpackage;
public final class f24 extends wu1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        xr1 xr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (xr1Var = this.e0) != null) {
            xr1Var.o2();
            this.e0.postDelayed(new xx3(this, (byte) 7), 100L);
        }
    }
}
