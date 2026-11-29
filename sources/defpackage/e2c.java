package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class e2c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final u2c c;

    public e2c(u2c u2cVar, boolean z, byte b) {
        this.a = b;
        this.c = u2cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        u2c u2cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                u2cVar.W0(f);
                if (z) {
                    u2cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = u2cVar.getParentActivity();
                i = ((e) u2cVar).classGuid;
                hm.g3(parentActivity, i);
                u2cVar.s0.setVisibility(8);
                u2cVar.U0(true);
                return;
            default:
                if (!z) {
                    u2cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
