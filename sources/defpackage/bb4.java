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
        dr8 dr8Var = db4Var.n;
        TextView textView = db4Var.h;
        l29 l29Var = db4Var.f;
        if (db4Var.x) {
            l29Var.setVisibility(4);
            textView.setVisibility(4);
            dr8Var.setVisibility(0);
            return;
        }
        if (db4Var.w) {
            l29Var.setVisibility(4);
        } else {
            textView.setVisibility(4);
        }
        dr8Var.setVisibility(8);
    }
}
