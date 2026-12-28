package defpackage;

import android.os.Bundle;
public final class g46 extends v71 {
    public final zm3 f;

    public g46(Bundle bundle, zm3 zm3Var) {
        super(bundle);
        this.f = zm3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
