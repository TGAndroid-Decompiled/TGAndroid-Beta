package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cb2 extends AnimatorListenerAdapter {
    public final byte a;
    public final db2 b;

    public cb2(db2 db2Var, byte b) {
        this.a = b;
        this.b = db2Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db2 db2Var = this.b;
        switch (b) {
            case 0:
                if (db2Var.U == animator) {
                    db2Var.getSubtitleTextView().setVisibility(4);
                    db2Var.U = null;
                    return;
                }
                return;
            default:
                db2Var.U = null;
                return;
        }
    }
}
