package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class i4b extends AnimatorListenerAdapter {
    public final byte a;
    public final l4b b;

    public i4b(l4b l4bVar, byte b) {
        this.a = b;
        this.b = l4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l4b l4bVar = this.b;
        switch (b) {
            case 0:
                l4bVar.l0 = false;
                return;
            case 1:
                l4bVar.l0 = false;
                return;
            case 2:
                l4bVar.Q.setVisibility(4);
                return;
            case 3:
                l4bVar.A0 = l4bVar.z0;
                l4bVar.d(l4bVar.c0);
                return;
            default:
                l4bVar.B0 = 1.0f;
                FrameLayout frameLayout = l4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(l4bVar.B0);
                l4bVar.invalidate();
                return;
        }
    }
}
