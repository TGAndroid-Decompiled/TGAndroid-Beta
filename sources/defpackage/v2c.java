package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v2c extends AnimatorListenerAdapter {
    public final byte a;
    public final z2c b;

    public v2c(z2c z2cVar, byte b) {
        this.a = b;
        this.b = z2cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z2c z2cVar = this.b;
        switch (b) {
            case 0:
                z2cVar.w = 0;
                z2cVar.n.setVisibility(8);
                return;
            case 1:
                z2cVar.w = 0;
                return;
            default:
                z2cVar.G.setVisibility(8);
                return;
        }
    }
}
