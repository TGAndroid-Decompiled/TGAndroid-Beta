package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class t1c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final k2c c;

    public t1c(k2c k2cVar, boolean z, byte b) {
        this.a = b;
        this.c = k2cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        k2c k2cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                k2cVar.V0(f);
                if (z) {
                    k2cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = k2cVar.getParentActivity();
                i = ((e) k2cVar).classGuid;
                gl.h3(parentActivity, i);
                k2cVar.s0.setVisibility(8);
                k2cVar.T0(true);
                return;
            default:
                if (!z) {
                    k2cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
