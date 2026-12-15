package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class o4b extends AnimatorListenerAdapter {
    public final byte a;
    public final r4b b;

    public o4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.l0 = false;
                return;
            case 1:
                r4bVar.l0 = false;
                return;
            case 2:
                r4bVar.Q.setVisibility(4);
                return;
            case 3:
                r4bVar.A0 = r4bVar.z0;
                r4bVar.d(r4bVar.c0);
                return;
            default:
                r4bVar.B0 = 1.0f;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(r4bVar.B0);
                r4bVar.invalidate();
                return;
        }
    }
}
