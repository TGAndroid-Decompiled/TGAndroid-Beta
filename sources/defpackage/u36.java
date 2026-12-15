package defpackage;

import android.os.Bundle;
public final class u36 extends p71 {
    public final nm3 f;

    public u36(Bundle bundle, nm3 nm3Var) {
        super(bundle);
        this.f = nm3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
