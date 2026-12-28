package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class fue extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final uue c;

    public fue(uue uueVar, boolean z, byte b) {
        this.a = b;
        this.c = uueVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        uue uueVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                uueVar.e1(f);
                if (z) {
                    uueVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = uueVar.getParentActivity();
                i = ((e) uueVar).classGuid;
                nm.l3(parentActivity, i);
                uueVar.v0.setVisibility(8);
                uueVar.c1(true);
                return;
            default:
                if (!z) {
                    uueVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
