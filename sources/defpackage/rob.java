package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rob extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final tob c;

    public rob(tob tobVar, int i, byte b) {
        this.a = b;
        this.c = tobVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tob tobVar = this.c;
        switch (b) {
            case 0:
                tobVar.r = 0;
                tobVar.setBackgroundColor(i);
                tobVar.invalidate();
                return;
            default:
                tobVar.setBackgroundColor(i);
                tobVar.r = 0;
                tobVar.invalidate();
                return;
        }
    }
}
