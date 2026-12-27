package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class f3e extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final u3e c;

    public f3e(u3e u3eVar, boolean z, byte b) {
        this.a = b;
        this.c = u3eVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        u3e u3eVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                u3eVar.e1(f);
                if (z) {
                    u3eVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = u3eVar.getParentActivity();
                i = ((e) u3eVar).classGuid;
                an.l3(parentActivity, i);
                u3eVar.v0.setVisibility(8);
                u3eVar.c1(true);
                return;
            default:
                if (!z) {
                    u3eVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
