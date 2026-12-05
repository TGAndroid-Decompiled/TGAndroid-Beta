package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fsb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final hsb c;

    public fsb(hsb hsbVar, int i, byte b) {
        this.a = b;
        this.c = hsbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        hsb hsbVar = this.c;
        switch (b) {
            case 0:
                hsbVar.r = 0;
                hsbVar.setBackgroundColor(i);
                hsbVar.invalidate();
                return;
            default:
                hsbVar.setBackgroundColor(i);
                hsbVar.r = 0;
                hsbVar.invalidate();
                return;
        }
    }
}
