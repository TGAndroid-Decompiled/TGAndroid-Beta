package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class mu extends AnimatorListenerAdapter {
    public final o a;

    public mu(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ol.d3(new c1(this, (byte) 20));
    }
}
