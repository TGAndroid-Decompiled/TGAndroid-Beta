package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class l4b extends AnimatorListenerAdapter {
    public final byte a;
    public final o4b b;

    public l4b(o4b o4bVar, byte b) {
        this.a = b;
        this.b = o4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                o4bVar.l0 = false;
                return;
            case 1:
                o4bVar.l0 = false;
                return;
            case 2:
                o4bVar.Q.setVisibility(4);
                return;
            case 3:
                o4bVar.A0 = o4bVar.z0;
                o4bVar.d(o4bVar.c0);
                return;
            default:
                o4bVar.B0 = 1.0f;
                FrameLayout frameLayout = o4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(o4bVar.B0);
                o4bVar.invalidate();
                return;
        }
    }
}
