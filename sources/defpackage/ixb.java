package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ixb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final kxb c;

    public ixb(kxb kxbVar, int i, byte b) {
        this.a = b;
        this.c = kxbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        kxb kxbVar = this.c;
        switch (b) {
            case 0:
                kxbVar.r = 0;
                kxbVar.setBackgroundColor(i);
                kxbVar.invalidate();
                return;
            default:
                kxbVar.setBackgroundColor(i);
                kxbVar.r = 0;
                kxbVar.invalidate();
                return;
        }
    }
}
