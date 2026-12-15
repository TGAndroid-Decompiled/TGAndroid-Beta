package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d7c extends AnimatorListenerAdapter {
    public final byte a;
    public final e7c b;

    public d7c(e7c e7cVar, byte b) {
        this.a = b;
        this.b = e7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e7c e7cVar = this.b;
        switch (b) {
            case 0:
                e7cVar.b.s.setVisibility(8);
                return;
            default:
                e7cVar.b.a.setVisibility(8);
                return;
        }
    }
}
