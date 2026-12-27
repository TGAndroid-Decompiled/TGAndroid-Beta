package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tse extends AnimatorListenerAdapter {
    public final byte a;
    public final use b;

    public tse(use useVar, byte b) {
        this.a = b;
        this.b = useVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        use useVar = this.b;
        switch (b) {
            case 0:
                useVar.b.setVisibility(8);
                return;
            default:
                useVar.c.setVisibility(8);
                return;
        }
    }
}
