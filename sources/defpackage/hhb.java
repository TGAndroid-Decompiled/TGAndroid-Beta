package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hhb extends AnimatorListenerAdapter {
    public final byte a;
    public final xgb b;

    public hhb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ohb ohbVar = xgbVar.b;
                mj9 mj9Var = ohbVar.u1;
                if (mj9Var != null) {
                    mj9Var.b();
                    ohbVar.w.removeView(ohbVar.u1);
                }
                ohbVar.u1 = null;
                ohbVar.U();
                return;
            default:
                super.onAnimationEnd(animator);
                mj9 mj9Var2 = xgbVar.b.u1;
                if (mj9Var2 != null) {
                    mj9Var2.a(true);
                    return;
                }
                return;
        }
    }
}
