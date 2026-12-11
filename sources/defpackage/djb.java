package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class djb extends AnimatorListenerAdapter {
    public final byte a;
    public final bkb b;

    public djb(bkb bkbVar, byte b) {
        this.a = b;
        this.b = bkbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.k2 = null;
                bkbVar.r.setTranslationY(0.0f);
                bkbVar.r.b(0.0f);
                return;
            case 1:
                bkbVar.n.removeView(bkbVar.N0);
                bkbVar.N0 = null;
                bkbVar.o2 = null;
                bkbVar.q2 = null;
                f36 f36Var = bkbVar.d1.M;
                boolean z = true;
                if (bkbVar.g0 == 1) {
                    z = false;
                }
                f36Var.b(z);
                return;
            default:
                ljb ljbVar = bkbVar.E2;
                if (ljbVar != null) {
                    if (ljbVar.getParent() != null) {
                        ((ViewGroup) bkbVar.E2.getParent()).removeView(bkbVar.E2);
                    }
                    bkbVar.E2 = null;
                }
                bkbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
