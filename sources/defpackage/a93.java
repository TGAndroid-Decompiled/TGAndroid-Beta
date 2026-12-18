package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class a93 extends AnimatorListenerAdapter {
    public final byte a;
    public final c93 b;

    public a93(c93 c93Var, byte b) {
        this.a = b;
        this.b = c93Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c93 c93Var = this.b;
        switch (b) {
            case 0:
                c93Var.f();
                return;
            default:
                c93Var.a(false);
                c93Var.j = 0.0f;
                hk9 hk9Var = c93Var.n;
                hk9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                hk9Var.setSkipDraw(false);
                c93Var.c.setVisibility(8);
                c93Var.f();
                return;
        }
    }
}
