package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class l73 extends AnimatorListenerAdapter {
    public final byte a;
    public final n73 b;

    public l73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                n73Var.f();
                return;
            default:
                n73Var.a(false);
                n73Var.j = 0.0f;
                nc9 nc9Var = n73Var.n;
                nc9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                nc9Var.setSkipDraw(false);
                n73Var.c.setVisibility(8);
                n73Var.f();
                return;
        }
    }
}
