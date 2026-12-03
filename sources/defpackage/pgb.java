package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class pgb extends AnimatorListenerAdapter {
    public final byte a;
    public final nhb b;

    public pgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.k2 = null;
                nhbVar.r.setTranslationY(0.0f);
                nhbVar.r.b(0.0f);
                return;
            case 1:
                nhbVar.n.removeView(nhbVar.N0);
                nhbVar.N0 = null;
                nhbVar.o2 = null;
                nhbVar.q2 = null;
                m16 m16Var = nhbVar.d1.M;
                boolean z = true;
                if (nhbVar.g0 == 1) {
                    z = false;
                }
                m16Var.b(z);
                return;
            default:
                xgb xgbVar = nhbVar.E2;
                if (xgbVar != null) {
                    if (xgbVar.getParent() != null) {
                        ((ViewGroup) nhbVar.E2.getParent()).removeView(nhbVar.E2);
                    }
                    nhbVar.E2 = null;
                }
                nhbVar.G2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
