package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fmd extends AnimatorListenerAdapter {
    public final byte a;
    public final gmd b;

    public fmd(gmd gmdVar, byte b) {
        this.a = b;
        this.b = gmdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gmd gmdVar = this.b;
        switch (b) {
            case 0:
                gmdVar.H = null;
                return;
            default:
                gmdVar.H = null;
                return;
        }
    }
}
