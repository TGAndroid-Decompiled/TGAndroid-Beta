package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class j73 extends AnimatorListenerAdapter {
    public final byte a;
    public final l73 b;

    public j73(l73 l73Var, byte b) {
        this.a = b;
        this.b = l73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l73 l73Var = this.b;
        switch (b) {
            case 0:
                l73Var.f();
                return;
            default:
                l73Var.a(false);
                l73Var.j = 0.0f;
                ec9 ec9Var = l73Var.n;
                ec9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ec9Var.setSkipDraw(false);
                l73Var.c.setVisibility(8);
                l73Var.f();
                return;
        }
    }
}
