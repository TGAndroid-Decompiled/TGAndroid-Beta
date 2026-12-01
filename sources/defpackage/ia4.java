package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ia4 extends AnimatorListenerAdapter {
    public final ka4 a;

    public ia4(ka4 ka4Var) {
        this.a = ka4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ka4 ka4Var = this.a;
        ep8 ep8Var = ka4Var.n;
        TextView textView = ka4Var.h;
        m09 m09Var = ka4Var.f;
        if (ka4Var.x) {
            m09Var.setVisibility(4);
            textView.setVisibility(4);
            ep8Var.setVisibility(0);
            return;
        }
        if (ka4Var.w) {
            m09Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        ep8Var.setVisibility(8);
    }
}
