package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pwc extends AnimatorListenerAdapter {
    public final byte a;
    public final qwc b;

    public pwc(qwc qwcVar, byte b) {
        this.a = b;
        this.b = qwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qwc qwcVar = this.b;
        switch (b) {
            case 0:
                qwcVar.b.setVisibility(8);
                return;
            default:
                qwcVar.c.setVisibility(8);
                return;
        }
    }
}
