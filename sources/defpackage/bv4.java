package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final fv4 b;

    public bv4(fv4 fv4Var, byte b) {
        this.a = b;
        this.b = fv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                j38.f(hwc.w0).d(new dp4(this, (byte) 11));
                return;
            default:
                j38.f(hwc.w0).d(new dp4(this, (byte) 12));
                return;
        }
    }
}
