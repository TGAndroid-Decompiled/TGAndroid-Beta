package defpackage;

import android.os.Bundle;
public final class h46 extends w71 {
    public final an3 f;

    public h46(Bundle bundle, an3 an3Var) {
        super(bundle);
        this.f = an3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
