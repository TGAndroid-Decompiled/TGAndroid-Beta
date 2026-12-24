package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s1a extends AnimatorListenerAdapter {
    public final byte a;
    public final y1a b;

    public s1a(y1a y1aVar, byte b) {
        this.a = b;
        this.b = y1aVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y1a y1aVar = this.b;
        switch (b) {
            case 0:
                y1aVar.Y = null;
                return;
            case 1:
                y1aVar.V = null;
                return;
            default:
                y1aVar.p0 = null;
                return;
        }
    }
}
