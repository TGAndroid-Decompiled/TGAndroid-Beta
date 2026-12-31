package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final qo4 b;

    public mo4(qo4 qo4Var, byte b) {
        this.a = b;
        this.b = qo4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ws7.f(zhf.w0).d(new lj4(this, (byte) 9));
                return;
            default:
                ws7.f(zhf.w0).d(new lj4(this, (byte) 10));
                return;
        }
    }
}
