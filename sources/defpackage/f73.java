package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class f73 extends AnimatorListenerAdapter {
    public final byte a;
    public final h73 b;

    public f73(h73 h73Var, byte b) {
        this.a = b;
        this.b = h73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h73 h73Var = this.b;
        switch (b) {
            case 0:
                h73Var.f();
                return;
            default:
                h73Var.a(false);
                h73Var.j = 0.0f;
                ib9 ib9Var = h73Var.n;
                ib9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                ib9Var.setSkipDraw(false);
                h73Var.c.setVisibility(8);
                h73Var.f();
                return;
        }
    }
}
