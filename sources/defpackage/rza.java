package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class rza extends AnimatorListenerAdapter {
    public final byte a;
    public final tza b;

    public rza(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.k0 = false;
                return;
            case 1:
                tzaVar.k0 = false;
                return;
            case 2:
                tzaVar.P.setVisibility(4);
                return;
            case 3:
                tzaVar.z0 = tzaVar.y0;
                tzaVar.d(tzaVar.b0);
                return;
            default:
                tzaVar.A0 = 1.0f;
                FrameLayout frameLayout = tzaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(tzaVar.A0);
                tzaVar.invalidate();
                return;
        }
    }
}
