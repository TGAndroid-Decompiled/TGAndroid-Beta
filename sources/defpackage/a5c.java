package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class a5c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final q5c c;

    public a5c(q5c q5cVar, boolean z, byte b) {
        this.a = b;
        this.c = q5cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        q5c q5cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                q5cVar.W0(f);
                if (z) {
                    q5cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = q5cVar.getParentActivity();
                i = ((e) q5cVar).classGuid;
                ol.h3(parentActivity, i);
                q5cVar.s0.setVisibility(8);
                q5cVar.U0(true);
                return;
            default:
                if (!z) {
                    q5cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
