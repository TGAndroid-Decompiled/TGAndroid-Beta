package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class v93 extends AnimatorListenerAdapter {
    public final byte a;
    public final x93 b;

    public v93(x93 x93Var, byte b) {
        this.a = b;
        this.b = x93Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x93 x93Var = this.b;
        switch (b) {
            case 0:
                x93Var.f();
                return;
            default:
                x93Var.a(false);
                x93Var.j = 0.0f;
                vl9 vl9Var = x93Var.n;
                vl9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                vl9Var.setSkipDraw(false);
                x93Var.c.setVisibility(8);
                x93Var.f();
                return;
        }
    }
}
