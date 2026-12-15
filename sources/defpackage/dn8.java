package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dn8 extends AnimatorListenerAdapter {
    public final byte a;
    public final en8 b;

    public dn8(en8 en8Var, byte b) {
        this.a = b;
        this.b = en8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                en8Var.h = false;
                en8Var.a = en8Var.c;
                en8Var.invalidate();
                int i = en8Var.K;
                if (i >= 0) {
                    en8Var.b(i);
                    en8Var.K = -1;
                    return;
                }
                return;
            default:
                en8Var.n = false;
                en8Var.h = false;
                en8Var.invalidate();
                int i2 = en8Var.K;
                if (i2 >= 0) {
                    en8Var.b(i2);
                    en8Var.K = -1;
                }
                en8Var.a();
                return;
        }
    }
}
