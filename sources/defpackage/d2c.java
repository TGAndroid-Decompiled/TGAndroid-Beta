package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d2c extends AnimatorListenerAdapter {
    public final byte a;
    public final h2c b;

    public d2c(h2c h2cVar, byte b) {
        this.a = b;
        this.b = h2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h2c h2cVar = this.b;
        switch (b) {
            case 0:
                h2cVar.w = 0;
                h2cVar.n.setVisibility(8);
                return;
            case 1:
                h2cVar.w = 0;
                return;
            default:
                h2cVar.G.setVisibility(8);
                return;
        }
    }
}
