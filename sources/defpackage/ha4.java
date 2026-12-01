package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class ha4 extends AnimatorListenerAdapter {
    public final ja4 a;

    public ha4(ja4 ja4Var) {
        this.a = ja4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ja4 ja4Var = this.a;
        bp8 bp8Var = ja4Var.n;
        TextView textView = ja4Var.h;
        j09 j09Var = ja4Var.f;
        if (ja4Var.x) {
            j09Var.setVisibility(4);
            textView.setVisibility(4);
            bp8Var.setVisibility(0);
            return;
        }
        if (ja4Var.w) {
            j09Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        bp8Var.setVisibility(8);
    }
}
