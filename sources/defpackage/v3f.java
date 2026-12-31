package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v3f extends AnimatorListenerAdapter {
    public final byte a;
    public final w3f b;

    public v3f(w3f w3fVar, byte b) {
        this.a = b;
        this.b = w3fVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w3f w3fVar = this.b;
        switch (b) {
            case 0:
                w3fVar.b.s.setVisibility(8);
                return;
            default:
                w3fVar.b.a.setVisibility(8);
                return;
        }
    }
}
