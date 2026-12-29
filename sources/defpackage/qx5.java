package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.s;
public final class qx5 extends AnimatorListenerAdapter {
    public final byte a;
    public final s b;

    public qx5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                sVar.postDelayed(new lx5(sVar, (byte) 2), 1500L);
                return;
            default:
                if (animator == sVar.i0) {
                    sVar.v();
                    sVar.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
