package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class seb extends AnimatorListenerAdapter {
    public final byte a;
    public final teb b;

    public seb(teb tebVar, byte b) {
        this.a = b;
        this.b = tebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        teb tebVar = this.b;
        switch (b) {
            case 0:
                tebVar.s.setVisibility(8);
                return;
            case 1:
                tebVar.s.setVisibility(8);
                return;
            default:
                tebVar.s.setVisibility(8);
                return;
        }
    }
}
