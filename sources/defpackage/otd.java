package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class otd extends AnimatorListenerAdapter {
    public final byte a;
    public final jud b;

    public otd(jud judVar, byte b) {
        this.a = b;
        this.b = judVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jud judVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                judVar.C0.invalidate();
                judVar.B0[1].setVisibility(8);
                judVar.h2 = null;
                return;
            case 1:
                judVar.G0 = null;
                return;
            case 2:
                if (judVar.I0.getTag() == null) {
                    judVar.I0.setVisibility(4);
                }
                judVar.M0 = null;
                return;
            case 3:
                if (judVar.J0.getTag() == null) {
                    judVar.J0.setVisibility(4);
                }
                judVar.N0 = null;
                return;
            case 4:
                ek1 ek1Var = judVar.m2;
                if (ek1Var != null) {
                    if (ek1Var.getParent() != null) {
                        ((ViewGroup) judVar.m2.getParent()).removeView(judVar.m2);
                    }
                    judVar.m2 = null;
                }
                judVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!judVar.u1.a()) {
                    judVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
