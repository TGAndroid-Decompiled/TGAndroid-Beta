package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class b6f extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final l6f c;

    public b6f(l6f l6fVar, boolean z, byte b) {
        this.a = b;
        this.c = l6fVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        l6f l6fVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                l6fVar.e1(f);
                if (z) {
                    l6fVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = l6fVar.getParentActivity();
                i = ((e) l6fVar).classGuid;
                pm.l3(parentActivity, i);
                l6fVar.v0.setVisibility(8);
                l6fVar.c1(true);
                return;
            default:
                if (!z) {
                    l6fVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
