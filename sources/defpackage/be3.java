package defpackage;

import android.animation.ValueAnimator;
public final class be3 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final je3 b;

    public be3(je3 je3Var, ig9 ig9Var, byte b) {
        this.a = b;
        this.b = je3Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        je3 je3Var = this.b;
        switch (b) {
            case 0:
                je3Var.Q();
                return;
            default:
                je3Var.M();
                return;
        }
    }
}
