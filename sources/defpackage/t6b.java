package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t6b extends AnimatorListenerAdapter {
    public final byte a;
    public final u6b b;

    public t6b(u6b u6bVar, byte b) {
        this.a = b;
        this.b = u6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u6b u6bVar = this.b;
        switch (b) {
            case 0:
                u6bVar.s.setVisibility(8);
                return;
            case 1:
                u6bVar.s.setVisibility(8);
                return;
            default:
                u6bVar.s.setVisibility(8);
                return;
        }
    }
}
