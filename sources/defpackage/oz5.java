package defpackage;

import android.os.Bundle;
public final class oz5 extends e61 {
    public final gk3 f;

    public oz5(Bundle bundle, gk3 gk3Var) {
        super(bundle);
        this.f = gk3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
