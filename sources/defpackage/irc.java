package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class irc extends AnimatorListenerAdapter {
    public final jrc a;

    public irc(jrc jrcVar) {
        this.a = jrcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        jrc jrcVar = this.a;
        jrcVar.e = jrcVar.c;
        jrcVar.f = jrcVar.d;
        SecureRandom secureRandom = Utilities.b;
        jrcVar.c = hm.L(12.0f) + secureRandom.nextInt(hm.L(16.0f));
        jrcVar.d = hm.L(12.0f) + secureRandom.nextInt(hm.L(16.0f));
        ValueAnimator valueAnimator = jrcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
