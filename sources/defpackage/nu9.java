package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nu9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ou9 b;

    public nu9(ou9 ou9Var, byte b) {
        this.a = b;
        this.b = ou9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                if (ou9Var.h != null) {
                    ou9Var.h = null;
                    ou9Var.e = 0.0f;
                    ou9Var.g();
                    ou9Var.n.e();
                    am3 am3Var = ou9Var.a;
                    if (am3Var != null) {
                        am3Var.onPause();
                        ou9Var.a.onFragmentDestroy();
                        ou9Var.removeAllViews();
                        ou9Var.a = null;
                        yv7.e().k(278, new Object[0]);
                    }
                    ou9Var.d(false);
                    return;
                }
                return;
            default:
                if (ou9Var.h != null) {
                    ou9Var.h = null;
                    ou9Var.d(true);
                    return;
                }
                return;
        }
    }
}
