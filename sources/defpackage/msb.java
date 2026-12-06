package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class msb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final osb c;

    public msb(osb osbVar, int i, byte b) {
        this.a = b;
        this.c = osbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        osb osbVar = this.c;
        switch (b) {
            case 0:
                osbVar.r = 0;
                osbVar.setBackgroundColor(i);
                osbVar.invalidate();
                return;
            default:
                osbVar.setBackgroundColor(i);
                osbVar.r = 0;
                osbVar.invalidate();
                return;
        }
    }
}
