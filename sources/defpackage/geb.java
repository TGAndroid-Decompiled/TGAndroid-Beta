package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class geb extends AnimatorListenerAdapter {
    public final byte a;
    public final ieb b;

    public geb(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ieb iebVar = this.b;
        switch (b) {
            case 0:
                iebVar.o0 = false;
                return;
            case 1:
                iebVar.o0 = false;
                return;
            case 2:
                iebVar.T.setVisibility(4);
                return;
            case 3:
                iebVar.D0 = iebVar.C0;
                iebVar.d(iebVar.f0);
                return;
            default:
                iebVar.E0 = 1.0f;
                FrameLayout frameLayout = iebVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(iebVar.E0);
                iebVar.invalidate();
                return;
        }
    }
}
