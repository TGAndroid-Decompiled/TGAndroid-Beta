package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class su8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wu8 b;

    public su8(wu8 wu8Var, byte b) {
        this.a = b;
        this.b = wu8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wu8 wu8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    return;
                }
                return;
            case 1:
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (wu8Var.getParent() != null) {
                    ((ViewGroup) wu8Var.getParent()).removeView(wu8Var);
                    return;
                }
                return;
        }
    }
}
