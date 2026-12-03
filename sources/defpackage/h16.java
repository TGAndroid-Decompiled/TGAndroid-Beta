package defpackage;

import android.os.Bundle;
public final class h16 extends c71 {
    public final sl3 f;

    public h16(Bundle bundle, sl3 sl3Var) {
        super(bundle);
        this.f = sl3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
