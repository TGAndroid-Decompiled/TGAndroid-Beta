package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class k9c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final z9c c;

    public k9c(z9c z9cVar, boolean z, byte b) {
        this.a = b;
        this.c = z9cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        z9c z9cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                z9cVar.X0(f);
                if (z) {
                    z9cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = z9cVar.getParentActivity();
                i = ((e) z9cVar).classGuid;
                bm.j3(parentActivity, i);
                z9cVar.s0.setVisibility(8);
                z9cVar.V0(true);
                return;
            default:
                if (!z) {
                    z9cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
