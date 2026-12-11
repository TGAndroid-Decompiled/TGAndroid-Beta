package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dtb extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final ftb c;

    public dtb(ftb ftbVar, int i, byte b) {
        this.a = b;
        this.c = ftbVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        ftb ftbVar = this.c;
        switch (b) {
            case 0:
                ftbVar.r = 0;
                ftbVar.setBackgroundColor(i);
                ftbVar.invalidate();
                return;
            default:
                ftbVar.setBackgroundColor(i);
                ftbVar.r = 0;
                ftbVar.invalidate();
                return;
        }
    }
}
