package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rub extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final tub c;

    public rub(tub tubVar, int i, byte b) {
        this.a = b;
        this.c = tubVar;
        this.b = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        int i = this.b;
        tub tubVar = this.c;
        switch (b) {
            case 0:
                tubVar.r = 0;
                tubVar.setBackgroundColor(i);
                tubVar.invalidate();
                return;
            default:
                tubVar.setBackgroundColor(i);
                tubVar.r = 0;
                tubVar.invalidate();
                return;
        }
    }
}
