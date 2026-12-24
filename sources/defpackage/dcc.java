package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class dcc extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final scc c;

    public dcc(scc sccVar, boolean z, byte b) {
        this.a = b;
        this.c = sccVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        scc sccVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                sccVar.X0(f);
                if (z) {
                    sccVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = sccVar.getParentActivity();
                i = ((e) sccVar).classGuid;
                bm.k3(parentActivity, i);
                sccVar.s0.setVisibility(8);
                sccVar.V0(true);
                return;
            default:
                if (!z) {
                    sccVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
