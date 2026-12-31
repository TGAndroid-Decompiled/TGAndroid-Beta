package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a26 extends AnimatorListenerAdapter {
    public final byte a;
    public final j26 b;

    public a26(j26 j26Var, byte b) {
        this.a = b;
        this.b = j26Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j26 j26Var = this.b;
        switch (b) {
            case 0:
                j26Var.O1.setTranslationY(0.0f);
                return;
            default:
                j26Var.R1 = false;
                j26Var.O1.setTranslationY(0.0f);
                j26Var.d0();
                return;
        }
    }
}
