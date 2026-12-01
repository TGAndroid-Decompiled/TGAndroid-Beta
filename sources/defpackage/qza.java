package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class qza extends AnimatorListenerAdapter {
    public final byte a;
    public final sza b;

    public qza(sza szaVar, byte b) {
        this.a = b;
        this.b = szaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sza szaVar = this.b;
        switch (b) {
            case 0:
                szaVar.k0 = false;
                return;
            case 1:
                szaVar.k0 = false;
                return;
            case 2:
                szaVar.P.setVisibility(4);
                return;
            case 3:
                szaVar.z0 = szaVar.y0;
                szaVar.d(szaVar.b0);
                return;
            default:
                szaVar.A0 = 1.0f;
                FrameLayout frameLayout = szaVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(szaVar.A0);
                szaVar.invalidate();
                return;
        }
    }
}
