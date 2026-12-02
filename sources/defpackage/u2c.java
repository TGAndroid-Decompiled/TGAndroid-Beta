package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u2c extends AnimatorListenerAdapter {
    public final byte a;
    public final v2c b;

    public u2c(v2c v2cVar, byte b) {
        this.a = b;
        this.b = v2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                v2cVar.b.s.setVisibility(8);
                return;
            default:
                v2cVar.b.a.setVisibility(8);
                return;
        }
    }
}
