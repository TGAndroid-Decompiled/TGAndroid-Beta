package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class bb4 extends AnimatorListenerAdapter {
    public final db4 a;

    public bb4(db4 db4Var) {
        this.a = db4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        db4 db4Var = this.a;
        tp8 tp8Var = db4Var.n;
        TextView textView = db4Var.h;
        d19 d19Var = db4Var.f;
        if (db4Var.x) {
            d19Var.setVisibility(4);
            textView.setVisibility(4);
            tp8Var.setVisibility(0);
            return;
        }
        if (db4Var.w) {
            d19Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        tp8Var.setVisibility(8);
    }
}
