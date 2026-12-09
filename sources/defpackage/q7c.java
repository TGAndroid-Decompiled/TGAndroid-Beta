package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class q7c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final f8c c;

    public q7c(f8c f8cVar, boolean z, byte b) {
        this.a = b;
        this.c = f8cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        f8c f8cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                f8cVar.W0(f);
                if (z) {
                    f8cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = f8cVar.getParentActivity();
                i = ((e) f8cVar).classGuid;
                bm.j3(parentActivity, i);
                f8cVar.s0.setVisibility(8);
                f8cVar.U0(true);
                return;
            default:
                if (!z) {
                    f8cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
