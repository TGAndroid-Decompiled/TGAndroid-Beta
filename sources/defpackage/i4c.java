package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class i4c extends AnimatorListenerAdapter {
    public final byte a;
    public final j4c b;

    public i4c(j4c j4cVar, byte b) {
        this.a = b;
        this.b = j4cVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j4c j4cVar = this.b;
        switch (b) {
            case 0:
                j4cVar.b.s.setVisibility(8);
                return;
            default:
                j4cVar.b.a.setVisibility(8);
                return;
        }
    }
}
