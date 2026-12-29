package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rie extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final tie c;

    public rie(tie tieVar, int i, byte b) {
        this.a = b;
        this.c = tieVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tie tieVar = this.c;
        switch (b) {
            case 0:
                tieVar.r = 0;
                tieVar.setBackgroundColor(i);
                tieVar.invalidate();
                return;
            default:
                tieVar.setBackgroundColor(i);
                tieVar.r = 0;
                tieVar.invalidate();
                return;
        }
    }
}
