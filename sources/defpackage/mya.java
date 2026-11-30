package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class mya extends AnimatorListenerAdapter {
    public final byte a;
    public final oya b;

    public mya(oya oyaVar, byte b) {
        this.a = b;
        this.b = oyaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oya oyaVar = this.b;
        switch (b) {
            case 0:
                oyaVar.k0 = false;
                return;
            case 1:
                oyaVar.k0 = false;
                return;
            case 2:
                oyaVar.P.setVisibility(4);
                return;
            case 3:
                oyaVar.z0 = oyaVar.y0;
                oyaVar.d(oyaVar.b0);
                return;
            default:
                oyaVar.A0 = 1.0f;
                FrameLayout frameLayout = oyaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(oyaVar.A0);
                oyaVar.invalidate();
                return;
        }
    }
}
