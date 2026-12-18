package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class k8c extends AnimatorListenerAdapter {
    public final byte a;
    public final f9c b;

    public k8c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                f9cVar.C0.invalidate();
                f9cVar.B0[1].setVisibility(8);
                f9cVar.h2 = null;
                return;
            case 1:
                f9cVar.G0 = null;
                return;
            case 2:
                if (f9cVar.I0.getTag() == null) {
                    f9cVar.I0.setVisibility(4);
                }
                f9cVar.M0 = null;
                return;
            case 3:
                if (f9cVar.J0.getTag() == null) {
                    f9cVar.J0.setVisibility(4);
                }
                f9cVar.N0 = null;
                return;
            case 4:
                mj1 mj1Var = f9cVar.m2;
                if (mj1Var != null) {
                    if (mj1Var.getParent() != null) {
                        ((ViewGroup) f9cVar.m2.getParent()).removeView(f9cVar.m2);
                    }
                    f9cVar.m2 = null;
                }
                f9cVar.o2 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                if (!f9cVar.u1.a()) {
                    f9cVar.W1.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
