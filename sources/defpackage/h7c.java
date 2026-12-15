package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h7c extends AnimatorListenerAdapter {
    public final byte a;
    public final i7c b;

    public h7c(i7c i7cVar, byte b) {
        this.a = b;
        this.b = i7cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i7c i7cVar = this.b;
        switch (b) {
            case 0:
                i7cVar.b.s.setVisibility(8);
                return;
            default:
                i7cVar.b.a.setVisibility(8);
                return;
        }
    }
}
