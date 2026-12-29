package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final mv4 b;

    public lv4(mv4 mv4Var, byte b) {
        this.a = b;
        this.b = mv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mv4 mv4Var = this.b;
        switch (b) {
            case 0:
                ex7.f(mv4Var.r.a).j(mv4Var.f);
                mv4Var.requestLayout();
                return;
            default:
                mv4Var.d = null;
                mv4Var.a = null;
                mv4Var.b = false;
                return;
        }
    }
}
