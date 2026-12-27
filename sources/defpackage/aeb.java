package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class aeb extends AnimatorListenerAdapter {
    public final byte a;
    public final ceb b;

    public aeb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ceb cebVar = this.b;
        switch (b) {
            case 0:
                cebVar.o0 = false;
                return;
            case 1:
                cebVar.o0 = false;
                return;
            case 2:
                cebVar.T.setVisibility(4);
                return;
            case 3:
                cebVar.D0 = cebVar.C0;
                cebVar.d(cebVar.f0);
                return;
            default:
                cebVar.E0 = 1.0f;
                FrameLayout frameLayout = cebVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(cebVar.E0);
                cebVar.invalidate();
                return;
        }
    }
}
