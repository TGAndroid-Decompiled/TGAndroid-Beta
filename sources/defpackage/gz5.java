package defpackage;

import android.os.Bundle;
public final class gz5 extends d71 {
    public final bl3 f;

    public gz5(Bundle bundle, bl3 bl3Var) {
        super(bundle);
        this.f = bl3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
