package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class p6c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final f7c c;

    public p6c(f7c f7cVar, boolean z, byte b) {
        this.a = b;
        this.c = f7cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        f7c f7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                f7cVar.W0(f);
                if (z) {
                    f7cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = f7cVar.getParentActivity();
                i = ((e) f7cVar).classGuid;
                pl.i3(parentActivity, i);
                f7cVar.s0.setVisibility(8);
                f7cVar.U0(true);
                return;
            default:
                if (!z) {
                    f7cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
