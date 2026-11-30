package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vfb extends AnimatorListenerAdapter {
    public final byte a;
    public final xfb b;

    public vfb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                jgb jgbVar = xfbVar.y0;
                jgbVar.Y = 0.0f;
                jgbVar.V();
                return;
            default:
                jgb jgbVar2 = xfbVar.y0;
                jgbVar2.X = 0.0f;
                jgbVar2.a0 = 0.0f;
                jgbVar2.V();
                return;
        }
    }
}
