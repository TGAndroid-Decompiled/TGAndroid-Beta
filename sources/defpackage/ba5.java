package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ba5 extends AnimatorListenerAdapter {
    public final byte a;
    public final db5 b;

    public ba5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.O1.setVisibility(4);
                db5Var.P1.setVisibility(4);
                db5Var.N1.setVisibility(4);
                return;
            default:
                db5Var.a2 = null;
                return;
        }
    }
}
