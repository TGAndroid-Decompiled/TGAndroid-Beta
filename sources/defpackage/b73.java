package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class b73 extends AnimatorListenerAdapter {
    public final byte a;
    public final d73 b;

    public b73(d73 d73Var, byte b) {
        this.a = b;
        this.b = d73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d73 d73Var = this.b;
        switch (b) {
            case 0:
                d73Var.f();
                return;
            default:
                d73Var.a(false);
                d73Var.j = 0.0f;
                za9 za9Var = d73Var.n;
                za9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                za9Var.setSkipDraw(false);
                d73Var.c.setVisibility(8);
                d73Var.f();
                return;
        }
    }
}
