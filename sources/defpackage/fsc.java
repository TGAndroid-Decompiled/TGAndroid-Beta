package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fsc extends AnimatorListenerAdapter {
    public final byte a;
    public final gsc b;

    public fsc(gsc gscVar, byte b) {
        this.a = b;
        this.b = gscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gsc gscVar = this.b;
        switch (b) {
            case 0:
                gscVar.b.setVisibility(8);
                return;
            default:
                gscVar.c.setVisibility(8);
                return;
        }
    }
}
