package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class jb4 extends AnimatorListenerAdapter {
    public final lb4 a;

    public jb4(lb4 lb4Var) {
        this.a = lb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lb4 lb4Var = this.a;
        ps8 ps8Var = lb4Var.n;
        TextView textView = lb4Var.h;
        f49 f49Var = lb4Var.f;
        if (lb4Var.x) {
            f49Var.setVisibility(4);
            textView.setVisibility(4);
            ps8Var.setVisibility(0);
            return;
        }
        if (lb4Var.w) {
            f49Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        ps8Var.setVisibility(8);
    }
}
