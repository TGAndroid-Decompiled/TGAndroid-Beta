package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fab extends AnimatorListenerAdapter {
    public final byte a;
    public final gab b;

    public fab(gab gabVar, byte b) {
        this.a = b;
        this.b = gabVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gab gabVar = this.b;
        switch (b) {
            case 0:
                gabVar.s.setVisibility(8);
                return;
            case 1:
                gabVar.s.setVisibility(8);
                return;
            default:
                gabVar.s.setVisibility(8);
                return;
        }
    }
}
