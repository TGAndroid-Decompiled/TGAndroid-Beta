package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class avb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final cvb c;

    public avb(cvb cvbVar, int i, byte b) {
        this.a = b;
        this.c = cvbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        cvb cvbVar = this.c;
        switch (b) {
            case 0:
                cvbVar.r = 0;
                cvbVar.setBackgroundColor(i);
                cvbVar.invalidate();
                return;
            default:
                cvbVar.setBackgroundColor(i);
                cvbVar.r = 0;
                cvbVar.invalidate();
                return;
        }
    }
}
