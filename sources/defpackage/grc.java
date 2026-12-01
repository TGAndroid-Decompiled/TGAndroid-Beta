package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class grc extends AnimatorListenerAdapter {
    public final byte a;
    public final hrc b;

    public grc(hrc hrcVar, byte b) {
        this.a = b;
        this.b = hrcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hrc hrcVar = this.b;
        switch (b) {
            case 0:
                hrcVar.b.setVisibility(8);
                return;
            default:
                hrcVar.c.setVisibility(8);
                return;
        }
    }
}
