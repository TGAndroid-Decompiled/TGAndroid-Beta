package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class m9c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final bac c;

    public m9c(bac bacVar, boolean z, byte b) {
        this.a = b;
        this.c = bacVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        bac bacVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bacVar.X0(f);
                if (z) {
                    bacVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = bacVar.getParentActivity();
                i = ((e) bacVar).classGuid;
                bm.j3(parentActivity, i);
                bacVar.s0.setVisibility(8);
                bacVar.V0(true);
                return;
            default:
                if (!z) {
                    bacVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
