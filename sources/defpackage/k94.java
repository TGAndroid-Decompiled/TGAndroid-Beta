package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class k94 extends AnimatorListenerAdapter {
    public final m94 a;

    public k94(m94 m94Var) {
        this.a = m94Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m94 m94Var = this.a;
        rm8 rm8Var = m94Var.n;
        TextView textView = m94Var.h;
        ay8 ay8Var = m94Var.f;
        if (m94Var.x) {
            ay8Var.setVisibility(4);
            textView.setVisibility(4);
            rm8Var.setVisibility(0);
            return;
        }
        if (m94Var.w) {
            ay8Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        rm8Var.setVisibility(8);
    }
}
