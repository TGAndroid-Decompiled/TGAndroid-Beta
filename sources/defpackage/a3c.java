package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class a3c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r3c c;

    public a3c(r3c r3cVar, boolean z, byte b) {
        this.a = b;
        this.c = r3cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        r3c r3cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r3cVar.V0(f);
                if (z) {
                    r3cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = r3cVar.getParentActivity();
                i = ((e) r3cVar).classGuid;
                hl.h3(parentActivity, i);
                r3cVar.s0.setVisibility(8);
                r3cVar.T0(true);
                return;
            default:
                if (!z) {
                    r3cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
