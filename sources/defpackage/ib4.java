package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ib4 extends AnimatorListenerAdapter {
    public final kb4 a;

    public ib4(kb4 kb4Var) {
        this.a = kb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        kb4 kb4Var = this.a;
        fs8 fs8Var = kb4Var.n;
        TextView textView = kb4Var.h;
        u39 u39Var = kb4Var.f;
        if (kb4Var.x) {
            u39Var.setVisibility(4);
            textView.setVisibility(4);
            fs8Var.setVisibility(0);
            return;
        }
        if (kb4Var.w) {
            u39Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        fs8Var.setVisibility(8);
    }
}
