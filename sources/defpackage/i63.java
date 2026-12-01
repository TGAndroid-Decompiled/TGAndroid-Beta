package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class i63 extends AnimatorListenerAdapter {
    public final byte a;
    public final k63 b;

    public i63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.f();
                return;
            default:
                k63Var.a(false);
                k63Var.j = 0.0f;
                y89 y89Var = k63Var.n;
                y89Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                y89Var.setSkipDraw(false);
                k63Var.c.setVisibility(8);
                k63Var.f();
                return;
        }
    }
}
