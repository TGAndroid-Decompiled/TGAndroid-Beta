package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class ca3 extends AnimatorListenerAdapter {
    public final byte a;
    public final ea3 b;

    public ca3(ea3 ea3Var, byte b) {
        this.a = b;
        this.b = ea3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ea3 ea3Var = this.b;
        switch (b) {
            case 0:
                ea3Var.f();
                return;
            default:
                ea3Var.a(false);
                ea3Var.j = 0.0f;
                bl9 bl9Var = ea3Var.n;
                bl9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                bl9Var.setSkipDraw(false);
                ea3Var.c.setVisibility(8);
                ea3Var.f();
                return;
        }
    }
}
