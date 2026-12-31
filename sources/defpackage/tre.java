package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tre extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final vre c;

    public tre(vre vreVar, int i, byte b) {
        this.a = b;
        this.c = vreVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        vre vreVar = this.c;
        switch (b) {
            case 0:
                vreVar.r = 0;
                vreVar.setBackgroundColor(i);
                vreVar.invalidate();
                return;
            default:
                vreVar.setBackgroundColor(i);
                vreVar.r = 0;
                vreVar.invalidate();
                return;
        }
    }
}
