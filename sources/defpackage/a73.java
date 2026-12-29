package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class a73 extends AnimatorListenerAdapter {
    public final byte a;
    public final c73 b;

    public a73(c73 c73Var, byte b) {
        this.a = b;
        this.b = c73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c73 c73Var = this.b;
        switch (b) {
            case 0:
                c73Var.f();
                return;
            default:
                c73Var.a(false);
                c73Var.j = 0.0f;
                ne9 ne9Var = c73Var.n;
                ne9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ne9Var.setSkipDraw(false);
                c73Var.c.setVisibility(8);
                c73Var.f();
                return;
        }
    }
}
