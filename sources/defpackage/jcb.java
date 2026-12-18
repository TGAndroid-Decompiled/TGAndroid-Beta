package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class jcb extends AnimatorListenerAdapter {
    public final byte a;
    public final lcb b;

    public jcb(lcb lcbVar, byte b) {
        this.a = b;
        this.b = lcbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lcb lcbVar = this.b;
        switch (b) {
            case 0:
                lcbVar.o0 = false;
                return;
            case 1:
                lcbVar.o0 = false;
                return;
            case 2:
                lcbVar.T.setVisibility(4);
                return;
            case 3:
                lcbVar.D0 = lcbVar.C0;
                lcbVar.d(lcbVar.f0);
                return;
            default:
                lcbVar.E0 = 1.0f;
                FrameLayout frameLayout = lcbVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(lcbVar.E0);
                lcbVar.invalidate();
                return;
        }
    }
}
