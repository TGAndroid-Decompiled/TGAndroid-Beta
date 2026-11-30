package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class m94 extends AnimatorListenerAdapter {
    public final o94 a;

    public m94(o94 o94Var) {
        this.a = o94Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o94 o94Var = this.a;
        zn8 zn8Var = o94Var.n;
        TextView textView = o94Var.h;
        jz8 jz8Var = o94Var.f;
        if (o94Var.x) {
            jz8Var.setVisibility(4);
            textView.setVisibility(4);
            zn8Var.setVisibility(0);
            return;
        }
        if (o94Var.w) {
            jz8Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        zn8Var.setVisibility(8);
    }
}
