package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class bkc extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final qkc c;

    public bkc(qkc qkcVar, boolean z, byte b) {
        this.a = b;
        this.c = qkcVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        qkc qkcVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                qkcVar.e1(f);
                if (z) {
                    qkcVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = qkcVar.getParentActivity();
                i = ((e) qkcVar).classGuid;
                cn.k3(parentActivity, i);
                qkcVar.v0.setVisibility(8);
                qkcVar.c1(true);
                return;
            default:
                if (!z) {
                    qkcVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
