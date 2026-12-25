package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class ric extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final gjc c;

    public ric(gjc gjcVar, boolean z, byte b) {
        this.a = b;
        this.c = gjcVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        gjc gjcVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                gjcVar.e1(f);
                if (z) {
                    gjcVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = gjcVar.getParentActivity();
                i = ((e) gjcVar).classGuid;
                cn.k3(parentActivity, i);
                gjcVar.v0.setVisibility(8);
                gjcVar.c1(true);
                return;
            default:
                if (!z) {
                    gjcVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
