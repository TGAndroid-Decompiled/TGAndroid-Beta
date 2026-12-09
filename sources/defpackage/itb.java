package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class itb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final ktb c;

    public itb(ktb ktbVar, int i, byte b) {
        this.a = b;
        this.c = ktbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        ktb ktbVar = this.c;
        switch (b) {
            case 0:
                ktbVar.r = 0;
                ktbVar.setBackgroundColor(i);
                ktbVar.invalidate();
                return;
            default:
                ktbVar.setBackgroundColor(i);
                ktbVar.r = 0;
                ktbVar.invalidate();
                return;
        }
    }
}
