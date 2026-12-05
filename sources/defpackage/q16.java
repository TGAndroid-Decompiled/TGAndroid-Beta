package defpackage;

import android.os.Bundle;
public final class q16 extends c71 {
    public final rl3 f;

    public q16(Bundle bundle, rl3 rl3Var) {
        super(bundle);
        this.f = rl3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
