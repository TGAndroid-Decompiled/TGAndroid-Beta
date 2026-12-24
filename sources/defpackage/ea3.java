package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class ea3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ga3 b;

    public ea3(ga3 ga3Var, byte b) {
        this.a = b;
        this.b = ga3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ga3 ga3Var = this.b;
        switch (b) {
            case 0:
                ga3Var.f();
                return;
            default:
                ga3Var.a(false);
                ga3Var.j = 0.0f;
                bm9 bm9Var = ga3Var.n;
                bm9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                bm9Var.setSkipDraw(false);
                ga3Var.c.setVisibility(8);
                ga3Var.f();
                return;
        }
    }
}
