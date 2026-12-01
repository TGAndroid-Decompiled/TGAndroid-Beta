package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jsc extends AnimatorListenerAdapter {
    public final byte a;
    public final lsc b;

    public jsc(lsc lscVar, byte b) {
        this.a = b;
        this.b = lscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lsc lscVar = this.b;
        switch (b) {
            case 0:
                lscVar.r = 0;
                lscVar.invalidate();
                return;
            default:
                lscVar.s = 0;
                lscVar.invalidate();
                return;
        }
    }
}
