package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class d4c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final t4c c;

    public d4c(t4c t4cVar, boolean z, byte b) {
        this.a = b;
        this.c = t4cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        t4c t4cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                t4cVar.V0(f);
                if (z) {
                    t4cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = t4cVar.getParentActivity();
                i = ((e) t4cVar).classGuid;
                gl.h3(parentActivity, i);
                t4cVar.s0.setVisibility(8);
                t4cVar.T0(true);
                return;
            default:
                if (!z) {
                    t4cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
