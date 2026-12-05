package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tuc extends AnimatorListenerAdapter {
    public final byte a;
    public final vuc b;

    public tuc(vuc vucVar, byte b) {
        this.a = b;
        this.b = vucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vuc vucVar = this.b;
        switch (b) {
            case 0:
                vucVar.r = 0;
                vucVar.invalidate();
                return;
            default:
                vucVar.s = 0;
                vucVar.invalidate();
                return;
        }
    }
}
