package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class txa extends AnimatorListenerAdapter {
    public final byte a;
    public final vxa b;

    public txa(vxa vxaVar, byte b) {
        this.a = b;
        this.b = vxaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vxa vxaVar = this.b;
        switch (b) {
            case 0:
                vxaVar.o0 = false;
                return;
            case 1:
                vxaVar.o0 = false;
                return;
            case 2:
                vxaVar.T.setVisibility(4);
                return;
            case 3:
                vxaVar.D0 = vxaVar.C0;
                vxaVar.d(vxaVar.f0);
                return;
            default:
                vxaVar.E0 = 1.0f;
                FrameLayout frameLayout = vxaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(vxaVar.E0);
                vxaVar.invalidate();
                return;
        }
    }
}
