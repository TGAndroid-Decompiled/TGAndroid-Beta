package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cuc extends AnimatorListenerAdapter {
    public final byte a;
    public final duc b;

    public cuc(duc ducVar, byte b) {
        this.a = b;
        this.b = ducVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        duc ducVar = this.b;
        switch (b) {
            case 0:
                ducVar.b.setVisibility(8);
                return;
            default:
                ducVar.c.setVisibility(8);
                return;
        }
    }
}
