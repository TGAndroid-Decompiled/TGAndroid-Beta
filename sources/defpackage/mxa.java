package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class mxa extends AnimatorListenerAdapter {
    public final byte a;
    public final oxa b;

    public mxa(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oxa oxaVar = this.b;
        switch (b) {
            case 0:
                oxaVar.k0 = false;
                return;
            case 1:
                oxaVar.k0 = false;
                return;
            case 2:
                oxaVar.P.setVisibility(4);
                return;
            case 3:
                oxaVar.z0 = oxaVar.y0;
                oxaVar.d(oxaVar.b0);
                return;
            default:
                oxaVar.A0 = 1.0f;
                FrameLayout frameLayout = oxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(oxaVar.A0);
                oxaVar.invalidate();
                return;
        }
    }
}
