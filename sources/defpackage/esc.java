package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class esc extends AnimatorListenerAdapter {
    public final byte a;
    public final gsc b;

    public esc(gsc gscVar, byte b) {
        this.a = b;
        this.b = gscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gsc gscVar = this.b;
        switch (b) {
            case 0:
                gscVar.r = 0;
                gscVar.invalidate();
                return;
            default:
                gscVar.s = 0;
                gscVar.invalidate();
                return;
        }
    }
}
