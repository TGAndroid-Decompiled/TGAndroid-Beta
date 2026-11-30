package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class exa extends AnimatorListenerAdapter {
    public final byte a;
    public final gxa b;

    public exa(gxa gxaVar, byte b) {
        this.a = b;
        this.b = gxaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gxa gxaVar = this.b;
        switch (b) {
            case 0:
                gxaVar.k0 = false;
                return;
            case 1:
                gxaVar.k0 = false;
                return;
            case 2:
                gxaVar.P.setVisibility(4);
                return;
            case 3:
                gxaVar.z0 = gxaVar.y0;
                gxaVar.d(gxaVar.b0);
                return;
            default:
                gxaVar.A0 = 1.0f;
                FrameLayout frameLayout = gxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(gxaVar.A0);
                gxaVar.invalidate();
                return;
        }
    }
}
