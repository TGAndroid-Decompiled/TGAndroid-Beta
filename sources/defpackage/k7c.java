package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class k7c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final z7c c;

    public k7c(z7c z7cVar, boolean z, byte b) {
        this.a = b;
        this.c = z7cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        z7c z7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                z7cVar.X0(f);
                if (z) {
                    z7cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = z7cVar.getParentActivity();
                i = ((e) z7cVar).classGuid;
                am.j3(parentActivity, i);
                z7cVar.s0.setVisibility(8);
                z7cVar.V0(true);
                return;
            default:
                if (!z) {
                    z7cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
