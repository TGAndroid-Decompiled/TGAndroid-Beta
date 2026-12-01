package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class tfb extends AnimatorListenerAdapter {
    public final byte a;
    public final rgb b;

    public tfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.k2 = null;
                rgbVar.r.setTranslationY(0.0f);
                rgbVar.r.b(0.0f);
                return;
            case 1:
                rgbVar.n.removeView(rgbVar.N0);
                rgbVar.N0 = null;
                rgbVar.o2 = null;
                rgbVar.q2 = null;
                s06 s06Var = rgbVar.d1.M;
                boolean z = true;
                if (rgbVar.g0 == 1) {
                    z = false;
                }
                s06Var.b(z);
                return;
            default:
                bgb bgbVar = rgbVar.E2;
                if (bgbVar != null) {
                    if (bgbVar.getParent() != null) {
                        ((ViewGroup) rgbVar.E2.getParent()).removeView(rgbVar.E2);
                    }
                    rgbVar.E2 = null;
                }
                rgbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
