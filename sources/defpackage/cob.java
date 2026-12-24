package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cob extends AnimatorListenerAdapter {
    public final byte a;
    public final eob b;

    public cob(eob eobVar, byte b) {
        this.a = b;
        this.b = eobVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eob eobVar = this.b;
        switch (b) {
            case 0:
                qob qobVar = eobVar.j0;
                qobVar.Y = 0.0f;
                qobVar.V();
                return;
            default:
                qob qobVar2 = eobVar.j0;
                qobVar2.X = 0.0f;
                qobVar2.a0 = 0.0f;
                qobVar2.V();
                return;
        }
    }
}
