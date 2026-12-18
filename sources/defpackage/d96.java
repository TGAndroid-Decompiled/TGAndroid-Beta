package defpackage;

import android.os.Bundle;
public final class d96 extends g81 {
    public final bp3 f;

    public d96(Bundle bundle, bp3 bp3Var) {
        super(bundle);
        this.f = bp3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
