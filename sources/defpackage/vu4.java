package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vu4 extends AnimatorListenerAdapter {
    public final byte a;
    public final zu4 b;

    public vu4(zu4 zu4Var, byte b) {
        this.a = b;
        this.b = zu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                e38.f(mfe.w0).d(new bp4(this, (byte) 10));
                return;
            default:
                e38.f(mfe.w0).d(new bp4(this, (byte) 11));
                return;
        }
    }
}
