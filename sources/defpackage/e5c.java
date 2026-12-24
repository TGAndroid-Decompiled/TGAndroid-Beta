package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e5c extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final g5c c;

    public e5c(g5c g5cVar, int i, byte b) {
        this.a = b;
        this.c = g5cVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        g5c g5cVar = this.c;
        switch (b) {
            case 0:
                g5cVar.r = 0;
                g5cVar.setBackgroundColor(i);
                g5cVar.invalidate();
                return;
            default:
                g5cVar.setBackgroundColor(i);
                g5cVar.r = 0;
                g5cVar.invalidate();
                return;
        }
    }
}
