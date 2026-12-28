package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fjf extends AnimatorListenerAdapter {
    public final byte a;
    public final gjf b;

    public fjf(gjf gjfVar, byte b) {
        this.a = b;
        this.b = gjfVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gjf gjfVar = this.b;
        switch (b) {
            case 0:
                gjfVar.b.setVisibility(8);
                return;
            default:
                gjfVar.c.setVisibility(8);
                return;
        }
    }
}
