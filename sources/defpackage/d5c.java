package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d5c extends AnimatorListenerAdapter {
    public final byte a;
    public final e5c b;

    public d5c(e5c e5cVar, byte b) {
        this.a = b;
        this.b = e5cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e5c e5cVar = this.b;
        switch (b) {
            case 0:
                e5cVar.b.s.setVisibility(8);
                return;
            default:
                e5cVar.b.a.setVisibility(8);
                return;
        }
    }
}
