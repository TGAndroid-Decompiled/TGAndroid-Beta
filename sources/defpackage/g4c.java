package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class g4c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final w4c c;

    public g4c(w4c w4cVar, boolean z, byte b) {
        this.a = b;
        this.c = w4cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        w4c w4cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                w4cVar.V0(f);
                if (z) {
                    w4cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = w4cVar.getParentActivity();
                i = ((e) w4cVar).classGuid;
                gl.h3(parentActivity, i);
                w4cVar.s0.setVisibility(8);
                w4cVar.T0(true);
                return;
            default:
                if (!z) {
                    w4cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
