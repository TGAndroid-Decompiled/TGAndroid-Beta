package defpackage;

import android.os.Bundle;
public final class la6 extends g91 {
    public final gq3 f;

    public la6(Bundle bundle, gq3 gq3Var) {
        super(bundle);
        this.f = gq3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
