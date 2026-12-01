package defpackage;

import android.os.Bundle;
public final class l06 extends p61 {
    public final yk3 f;

    public l06(Bundle bundle, yk3 yk3Var) {
        super(bundle);
        this.f = yk3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
