package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class ixe extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final xxe c;

    public ixe(xxe xxeVar, boolean z, byte b) {
        this.a = b;
        this.c = xxeVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        xxe xxeVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                xxeVar.e1(f);
                if (z) {
                    xxeVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = xxeVar.getParentActivity();
                i = ((e) xxeVar).classGuid;
                nm.l3(parentActivity, i);
                xxeVar.v0.setVisibility(8);
                xxeVar.c1(true);
                return;
            default:
                if (!z) {
                    xxeVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
