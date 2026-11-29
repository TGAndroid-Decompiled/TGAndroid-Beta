package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class j63 extends AnimatorListenerAdapter {
    public final byte a;
    public final l63 b;

    public j63(l63 l63Var, byte b) {
        this.a = b;
        this.b = l63Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l63 l63Var = this.b;
        switch (b) {
            case 0:
                l63Var.f();
                return;
            default:
                l63Var.a(false);
                l63Var.j = 0.0f;
                x69 x69Var = l63Var.n;
                x69Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                x69Var.setSkipDraw(false);
                l63Var.c.setVisibility(8);
                l63Var.f();
                return;
        }
    }
}
