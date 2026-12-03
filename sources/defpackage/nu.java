package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class nu extends AnimatorListenerAdapter {
    public final o a;

    public nu(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pl.e3(new c1(this, (byte) 20));
    }
}
