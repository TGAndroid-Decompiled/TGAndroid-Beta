package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class jg4 extends AnimatorListenerAdapter {
    public final lg4 a;

    public jg4(lg4 lg4Var) {
        this.a = lg4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lg4 lg4Var = this.a;
        n19 n19Var = lg4Var.n;
        TextView textView = lg4Var.h;
        id9 id9Var = lg4Var.f;
        if (lg4Var.x) {
            id9Var.setVisibility(4);
            textView.setVisibility(4);
            n19Var.setVisibility(0);
            return;
        }
        if (lg4Var.w) {
            id9Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        n19Var.setVisibility(8);
    }
}
