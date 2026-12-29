package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class p4b extends AnimatorListenerAdapter {
    public final byte a;
    public final r4b b;

    public p4b(r4b r4bVar, byte b) {
        this.a = b;
        this.b = r4bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r4b r4bVar = this.b;
        switch (b) {
            case 0:
                r4bVar.o0 = false;
                return;
            case 1:
                r4bVar.o0 = false;
                return;
            case 2:
                r4bVar.T.setVisibility(4);
                return;
            case 3:
                r4bVar.D0 = r4bVar.C0;
                r4bVar.d(r4bVar.f0);
                return;
            default:
                r4bVar.E0 = 1.0f;
                FrameLayout frameLayout = r4bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(r4bVar.E0);
                r4bVar.invalidate();
                return;
        }
    }
}
