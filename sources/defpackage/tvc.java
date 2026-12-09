package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tvc extends AnimatorListenerAdapter {
    public final byte a;
    public final vvc b;

    public tvc(vvc vvcVar, byte b) {
        this.a = b;
        this.b = vvcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vvc vvcVar = this.b;
        switch (b) {
            case 0:
                vvcVar.r = 0;
                vvcVar.invalidate();
                return;
            default:
                vvcVar.s = 0;
                vvcVar.invalidate();
                return;
        }
    }
}
