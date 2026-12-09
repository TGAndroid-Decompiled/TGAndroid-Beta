package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class b3b extends AnimatorListenerAdapter {
    public final byte a;
    public final d3b b;

    public b3b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.l0 = false;
                return;
            case 1:
                d3bVar.l0 = false;
                return;
            case 2:
                d3bVar.Q.setVisibility(4);
                return;
            case 3:
                d3bVar.A0 = d3bVar.z0;
                d3bVar.d(d3bVar.c0);
                return;
            default:
                d3bVar.B0 = 1.0f;
                FrameLayout frameLayout = d3bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(d3bVar.B0);
                d3bVar.invalidate();
                return;
        }
    }
}
