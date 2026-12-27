package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class br3 extends AnimatorListenerAdapter {
    public final byte a;
    public final pp9 b;
    public final vl3 c;
    public final yn3 d;

    public br3(yn3 yn3Var, pp9 pp9Var, vl3 vl3Var, byte b) {
        this.a = b;
        this.d = yn3Var;
        this.b = pp9Var;
        this.c = vl3Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pp9 pp9Var = this.b;
        yn3 yn3Var = this.d;
        vl3 vl3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                vl3Var.setClipProgress(0.0f);
                vl3Var.setElevation(0.0f);
                yn3Var.d(pp9Var);
                yn3Var.x.remove(pp9Var);
                yn3Var.A();
                return;
            default:
                animator.removeAllListeners();
                vl3Var.setClipProgress(0.0f);
                vl3Var.setElevation(0.0f);
                yn3Var.d(pp9Var);
                yn3Var.x.remove(pp9Var);
                yn3Var.A();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        yn3 yn3Var = this.d;
        switch (b) {
            case 0:
                yn3Var.y();
                return;
            default:
                yn3Var.y();
                return;
        }
    }
}
