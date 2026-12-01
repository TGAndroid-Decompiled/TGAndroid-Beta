package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b2c extends AnimatorListenerAdapter {
    public final byte a;
    public final c2c b;

    public b2c(c2c c2cVar, byte b) {
        this.a = b;
        this.b = c2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c2c c2cVar = this.b;
        switch (b) {
            case 0:
                c2cVar.b.s.setVisibility(8);
                return;
            default:
                c2cVar.b.a.setVisibility(8);
                return;
        }
    }
}
