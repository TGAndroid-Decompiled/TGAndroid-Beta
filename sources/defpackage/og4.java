package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class og4 extends AnimatorListenerAdapter {
    public final qg4 a;

    public og4(qg4 qg4Var) {
        this.a = qg4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qg4 qg4Var = this.a;
        r09 r09Var = qg4Var.n;
        TextView textView = qg4Var.h;
        mc9 mc9Var = qg4Var.f;
        if (qg4Var.x) {
            mc9Var.setVisibility(4);
            textView.setVisibility(4);
            r09Var.setVisibility(0);
            return;
        }
        if (qg4Var.w) {
            mc9Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        r09Var.setVisibility(8);
    }
}
