package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v95 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec5 b;
    public final db5 c;

    public v95(db5 db5Var, ec5 ec5Var, byte b) {
        this.a = b;
        this.c = db5Var;
        this.b = ec5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db5 db5Var = this.c;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                if (ec5Var.getParent() != null) {
                    db5Var.b.removeView(ec5Var);
                    return;
                }
                return;
            default:
                if (ec5Var.getParent() != null) {
                    db5Var.b.removeView(ec5Var);
                    return;
                }
                return;
        }
    }
}
