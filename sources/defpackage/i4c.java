package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class i4c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final y4c c;

    public i4c(y4c y4cVar, boolean z, byte b) {
        this.a = b;
        this.c = y4cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        y4c y4cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                y4cVar.W0(f);
                if (z) {
                    y4cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = y4cVar.getParentActivity();
                i = ((e) y4cVar).classGuid;
                gl.h3(parentActivity, i);
                y4cVar.s0.setVisibility(8);
                y4cVar.U0(true);
                return;
            default:
                if (!z) {
                    y4cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
