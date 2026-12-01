package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hsc extends AnimatorListenerAdapter {
    public final byte a;
    public final jsc b;

    public hsc(jsc jscVar, byte b) {
        this.a = b;
        this.b = jscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jsc jscVar = this.b;
        switch (b) {
            case 0:
                jscVar.r = 0;
                jscVar.invalidate();
                return;
            default:
                jscVar.s = 0;
                jscVar.invalidate();
                return;
        }
    }
}
