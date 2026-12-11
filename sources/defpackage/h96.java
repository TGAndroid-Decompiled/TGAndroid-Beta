package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h96 extends AnimatorListenerAdapter {
    public final byte a;
    public final i96 b;
    public final j96 c;

    public h96(j96 j96Var, i96 i96Var, byte b) {
        this.a = b;
        this.c = j96Var;
        this.b = i96Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j96 j96Var = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.f = null;
                j96Var.a();
                return;
            default:
                i96Var.f = null;
                j96Var.a();
                return;
        }
    }
}
