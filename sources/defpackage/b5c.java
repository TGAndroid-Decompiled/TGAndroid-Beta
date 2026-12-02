package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class b5c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r5c c;

    public b5c(r5c r5cVar, boolean z, byte b) {
        this.a = b;
        this.c = r5cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        r5c r5cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                r5cVar.W0(f);
                if (z) {
                    r5cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = r5cVar.getParentActivity();
                i = ((e) r5cVar).classGuid;
                ol.h3(parentActivity, i);
                r5cVar.s0.setVisibility(8);
                r5cVar.U0(true);
                return;
            default:
                if (!z) {
                    r5cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
