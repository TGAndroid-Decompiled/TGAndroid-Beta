package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b2c extends AnimatorListenerAdapter {
    public final byte a;
    public final f2c b;

    public b2c(f2c f2cVar, byte b) {
        this.a = b;
        this.b = f2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f2c f2cVar = this.b;
        switch (b) {
            case 0:
                f2cVar.w = 0;
                f2cVar.n.setVisibility(8);
                return;
            case 1:
                f2cVar.w = 0;
                return;
            default:
                f2cVar.G.setVisibility(8);
                return;
        }
    }
}
