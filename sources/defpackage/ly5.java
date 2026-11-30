package defpackage;

import android.os.Bundle;
public final class ly5 extends e61 {
    public final dk3 f;

    public ly5(Bundle bundle, dk3 dk3Var) {
        super(bundle);
        this.f = dk3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
