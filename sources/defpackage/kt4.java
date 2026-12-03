package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final lt4 b;

    public kt4(lt4 lt4Var, byte b) {
        this.a = b;
        this.b = lt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lt4 lt4Var = this.b;
        switch (b) {
            case 0:
                ds7.f(lt4Var.r.a).j(lt4Var.f);
                lt4Var.requestLayout();
                return;
            default:
                lt4Var.d = null;
                lt4Var.a = null;
                lt4Var.b = false;
                return;
        }
    }
}
