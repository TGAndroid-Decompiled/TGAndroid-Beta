package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class qdb extends AnimatorListenerAdapter {
    public final byte a;
    public final neb b;

    public qdb(neb nebVar, byte b) {
        this.a = b;
        this.b = nebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        neb nebVar = this.b;
        switch (b) {
            case 0:
                nebVar.n2 = null;
                nebVar.r.setTranslationY(0.0f);
                nebVar.r.b(0.0f);
                return;
            case 1:
                nebVar.n.removeView(nebVar.Q0);
                nebVar.Q0 = null;
                nebVar.r2 = null;
                nebVar.t2 = null;
                d16 d16Var = nebVar.g1.P;
                boolean z = true;
                if (nebVar.j0 == 1) {
                    z = false;
                }
                d16Var.b(z);
                return;
            default:
                ydb ydbVar = nebVar.H2;
                if (ydbVar != null) {
                    if (ydbVar.getParent() != null) {
                        ((ViewGroup) nebVar.H2.getParent()).removeView(nebVar.H2);
                    }
                    nebVar.H2 = null;
                }
                nebVar.J2 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }
}
