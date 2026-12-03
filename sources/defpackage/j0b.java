package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class j0b extends AnimatorListenerAdapter {
    public final byte a;
    public final l0b b;

    public j0b(l0b l0bVar, byte b) {
        this.a = b;
        this.b = l0bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l0b l0bVar = this.b;
        switch (b) {
            case 0:
                l0bVar.k0 = false;
                return;
            case 1:
                l0bVar.k0 = false;
                return;
            case 2:
                l0bVar.P.setVisibility(4);
                return;
            case 3:
                l0bVar.z0 = l0bVar.y0;
                l0bVar.d(l0bVar.b0);
                return;
            default:
                l0bVar.A0 = 1.0f;
                FrameLayout frameLayout = l0bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(l0bVar.A0);
                l0bVar.invalidate();
                return;
        }
    }
}
