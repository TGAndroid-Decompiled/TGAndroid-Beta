package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class d9c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final s9c c;

    public d9c(s9c s9cVar, boolean z, byte b) {
        this.a = b;
        this.c = s9cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        s9c s9cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                s9cVar.X0(f);
                if (z) {
                    s9cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = s9cVar.getParentActivity();
                i = ((e) s9cVar).classGuid;
                bm.j3(parentActivity, i);
                s9cVar.s0.setVisibility(8);
                s9cVar.V0(true);
                return;
            default:
                if (!z) {
                    s9cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
