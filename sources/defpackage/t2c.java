package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t2c extends AnimatorListenerAdapter {
    public final byte a;
    public final u2c b;

    public t2c(u2c u2cVar, byte b) {
        this.a = b;
        this.b = u2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u2c u2cVar = this.b;
        switch (b) {
            case 0:
                u2cVar.b.s.setVisibility(8);
                return;
            default:
                u2cVar.b.a.setVisibility(8);
                return;
        }
    }
}
