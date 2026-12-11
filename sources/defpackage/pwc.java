package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class pwc extends AnimatorListenerAdapter {
    public final qwc a;

    public pwc(qwc qwcVar) {
        this.a = qwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        qwc qwcVar = this.a;
        qwcVar.e = qwcVar.c;
        qwcVar.f = qwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        qwcVar.c = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        qwcVar.d = am.M(12.0f) + secureRandom.nextInt(am.M(16.0f));
        ValueAnimator valueAnimator = qwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
