package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class iuc extends AnimatorListenerAdapter {
    public final juc a;

    public iuc(juc jucVar) {
        this.a = jucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        juc jucVar = this.a;
        jucVar.e = jucVar.c;
        jucVar.f = jucVar.d;
        SecureRandom secureRandom = Utilities.b;
        jucVar.c = pl.M(12.0f) + secureRandom.nextInt(pl.M(16.0f));
        jucVar.d = pl.M(12.0f) + secureRandom.nextInt(pl.M(16.0f));
        ValueAnimator valueAnimator = jucVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
