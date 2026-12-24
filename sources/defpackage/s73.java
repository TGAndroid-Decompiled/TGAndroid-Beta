package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class s73 extends AnimatorListenerAdapter {
    public final byte a;
    public final u73 b;

    public s73(u73 u73Var, byte b) {
        this.a = b;
        this.b = u73Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u73 u73Var = this.b;
        switch (b) {
            case 0:
                u73Var.f();
                return;
            default:
                u73Var.a(false);
                u73Var.j = 0.0f;
                hf9 hf9Var = u73Var.n;
                hf9Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                hf9Var.setSkipDraw(false);
                u73Var.c.setVisibility(8);
                u73Var.f();
                return;
        }
    }
}
