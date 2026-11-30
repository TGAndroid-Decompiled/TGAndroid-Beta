package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.Utilities;
public final class n53 extends AnimatorListenerAdapter {
    public final byte a;
    public final p53 b;

    public n53(p53 p53Var, byte b) {
        this.a = b;
        this.b = p53Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p53 p53Var = this.b;
        switch (b) {
            case 0:
                p53Var.f();
                return;
            default:
                p53Var.a(false);
                p53Var.j = 0.0f;
                w79 w79Var = p53Var.n;
                w79Var.setCustomEmojiEnterProgress(Utilities.i(0.0f, 1.0f, 0.0f));
                w79Var.setSkipDraw(false);
                p53Var.c.setVisibility(8);
                p53Var.f();
                return;
        }
    }
}
