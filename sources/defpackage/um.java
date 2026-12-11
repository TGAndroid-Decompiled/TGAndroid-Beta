package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um extends AnimatorListenerAdapter {
    public final byte a;
    public final an b;

    public um(an anVar, byte b) {
        this.a = b;
        this.b = anVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                an.e(anVar);
                an.f();
                return;
            case 1:
                an.e(anVar);
                if (an.a(anVar) != null) {
                    an.a(anVar).run();
                    an.d(anVar);
                    return;
                }
                return;
            default:
                an.b(anVar);
                return;
        }
    }
}
