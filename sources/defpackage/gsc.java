package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gsc extends AnimatorListenerAdapter {
    public final byte a;
    public final hsc b;

    public gsc(hsc hscVar, byte b) {
        this.a = b;
        this.b = hscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hsc hscVar = this.b;
        switch (b) {
            case 0:
                hscVar.b.setVisibility(8);
                return;
            default:
                hscVar.c.setVisibility(8);
                return;
        }
    }
}
