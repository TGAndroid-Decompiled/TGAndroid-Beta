package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gr3 extends AnimatorListenerAdapter {
    public final byte a;
    public final vo9 b;
    public final am3 c;
    public final do3 d;

    public gr3(do3 do3Var, vo9 vo9Var, am3 am3Var, byte b) {
        this.a = b;
        this.d = do3Var;
        this.b = vo9Var;
        this.c = am3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vo9 vo9Var = this.b;
        do3 do3Var = this.d;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                am3Var.setClipProgress(0.0f);
                am3Var.setElevation(0.0f);
                do3Var.d(vo9Var);
                do3Var.x.remove(vo9Var);
                do3Var.A();
                return;
            default:
                animator.removeAllListeners();
                am3Var.setClipProgress(0.0f);
                am3Var.setElevation(0.0f);
                do3Var.d(vo9Var);
                do3Var.x.remove(vo9Var);
                do3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        do3 do3Var = this.d;
        switch (b) {
            case 0:
                do3Var.y();
                return;
            default:
                do3Var.y();
                return;
        }
    }
}
