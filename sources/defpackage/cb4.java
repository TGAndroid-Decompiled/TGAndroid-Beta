package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class cb4 extends AnimatorListenerAdapter {
    public final eb4 a;

    public cb4(eb4 eb4Var) {
        this.a = eb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        eb4 eb4Var = this.a;
        up8 up8Var = eb4Var.n;
        TextView textView = eb4Var.h;
        e19 e19Var = eb4Var.f;
        if (eb4Var.x) {
            e19Var.setVisibility(4);
            textView.setVisibility(4);
            up8Var.setVisibility(0);
            return;
        }
        if (eb4Var.w) {
            e19Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        up8Var.setVisibility(8);
    }
}
