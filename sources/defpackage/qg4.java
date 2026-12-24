package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class qg4 extends AnimatorListenerAdapter {
    public final sg4 a;

    public qg4(sg4 sg4Var) {
        this.a = sg4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        sg4 sg4Var = this.a;
        q19 q19Var = sg4Var.n;
        TextView textView = sg4Var.h;
        md9 md9Var = sg4Var.f;
        if (sg4Var.x) {
            md9Var.setVisibility(4);
            textView.setVisibility(4);
            q19Var.setVisibility(0);
            return;
        }
        if (sg4Var.w) {
            md9Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        q19Var.setVisibility(8);
    }
}
