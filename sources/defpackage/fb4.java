package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class fb4 extends AnimatorListenerAdapter {
    public final hb4 a;

    public fb4(hb4 hb4Var) {
        this.a = hb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hb4 hb4Var = this.a;
        kr8 kr8Var = hb4Var.n;
        TextView textView = hb4Var.h;
        u29 u29Var = hb4Var.f;
        if (hb4Var.x) {
            u29Var.setVisibility(4);
            textView.setVisibility(4);
            kr8Var.setVisibility(0);
            return;
        }
        if (hb4Var.w) {
            u29Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        kr8Var.setVisibility(8);
    }
}
