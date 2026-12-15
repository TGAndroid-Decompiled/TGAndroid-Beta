package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ia6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ja6 b;
    public final ka6 c;

    public ia6(ka6 ka6Var, ja6 ja6Var, byte b) {
        this.a = b;
        this.c = ka6Var;
        this.b = ja6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ka6 ka6Var = this.c;
        ja6 ja6Var = this.b;
        switch (b) {
            case 0:
                ja6Var.f = null;
                ka6Var.a();
                return;
            default:
                ja6Var.f = null;
                ka6Var.a();
                return;
        }
    }
}
