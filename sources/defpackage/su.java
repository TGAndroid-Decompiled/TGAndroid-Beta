package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.o;
public final class su extends AnimatorListenerAdapter {
    public final o a;

    public su(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ul.e3(new c1(this, (byte) 20));
    }
}
