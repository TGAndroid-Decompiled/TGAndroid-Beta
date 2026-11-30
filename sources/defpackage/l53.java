package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class l53 extends AnimatorListenerAdapter {
    public final byte a;
    public final n53 b;

    public l53(n53 n53Var, byte b) {
        this.a = b;
        this.b = n53Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        n53 n53Var = this.b;
        switch (b) {
            case 0:
                n53Var.f();
                return;
            default:
                n53Var.a(false);
                n53Var.j = 0.0f;
                q69 q69Var = n53Var.n;
                q69Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                q69Var.setSkipDraw(false);
                n53Var.c.setVisibility(8);
                n53Var.f();
                return;
        }
    }
}
