package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kvc extends AnimatorListenerAdapter {
    public final byte a;
    public final mvc b;

    public kvc(mvc mvcVar, byte b) {
        this.a = b;
        this.b = mvcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mvc mvcVar = this.b;
        switch (b) {
            case 0:
                mvcVar.r = 0;
                mvcVar.invalidate();
                return;
            default:
                mvcVar.s = 0;
                mvcVar.invalidate();
                return;
        }
    }
}
