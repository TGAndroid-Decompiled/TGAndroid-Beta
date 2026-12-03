package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class c73 extends AnimatorListenerAdapter {
    public final byte a;
    public final e73 b;

    public c73(e73 e73Var, byte b) {
        this.a = b;
        this.b = e73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e73 e73Var = this.b;
        switch (b) {
            case 0:
                e73Var.f();
                return;
            default:
                e73Var.a(false);
                e73Var.j = 0.0f;
                s99 s99Var = e73Var.n;
                s99Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                s99Var.setSkipDraw(false);
                e73Var.c.setVisibility(8);
                e73Var.f();
                return;
        }
    }
}
