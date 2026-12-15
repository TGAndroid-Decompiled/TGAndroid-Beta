package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class o9c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final dac c;

    public o9c(dac dacVar, boolean z, byte b) {
        this.a = b;
        this.c = dacVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        dac dacVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                dacVar.X0(f);
                if (z) {
                    dacVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = dacVar.getParentActivity();
                i = ((e) dacVar).classGuid;
                bm.j3(parentActivity, i);
                dacVar.s0.setVisibility(8);
                dacVar.V0(true);
                return;
            default:
                if (!z) {
                    dacVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
