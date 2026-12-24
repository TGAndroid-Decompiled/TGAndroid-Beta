package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class i6b extends AnimatorListenerAdapter {
    public final byte a;
    public final k6b b;

    public i6b(k6b k6bVar, byte b) {
        this.a = b;
        this.b = k6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6b k6bVar = this.b;
        switch (b) {
            case 0:
                k6bVar.l0 = false;
                return;
            case 1:
                k6bVar.l0 = false;
                return;
            case 2:
                k6bVar.Q.setVisibility(4);
                return;
            case 3:
                k6bVar.A0 = k6bVar.z0;
                k6bVar.d(k6bVar.c0);
                return;
            default:
                k6bVar.B0 = 1.0f;
                FrameLayout frameLayout = k6bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(k6bVar.B0);
                k6bVar.invalidate();
                return;
        }
    }
}
