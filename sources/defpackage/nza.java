package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class nza extends AnimatorListenerAdapter {
    public final byte a;
    public final pza b;

    public nza(pza pzaVar, byte b) {
        this.a = b;
        this.b = pzaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pza pzaVar = this.b;
        switch (b) {
            case 0:
                pzaVar.k0 = false;
                return;
            case 1:
                pzaVar.k0 = false;
                return;
            case 2:
                pzaVar.P.setVisibility(4);
                return;
            case 3:
                pzaVar.z0 = pzaVar.y0;
                pzaVar.d(pzaVar.b0);
                return;
            default:
                pzaVar.A0 = 1.0f;
                FrameLayout frameLayout = pzaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(pzaVar.A0);
                pzaVar.invalidate();
                return;
        }
    }
}
