package defpackage;

import android.os.Bundle;
public final class ia6 extends e91 {
    public final eq3 f;

    public ia6(Bundle bundle, eq3 eq3Var) {
        super(bundle);
        this.f = eq3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
