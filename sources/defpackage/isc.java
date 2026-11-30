package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class isc extends AnimatorListenerAdapter {
    public final jsc a;

    public isc(jsc jscVar) {
        this.a = jscVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        jsc jscVar = this.a;
        jscVar.e = jscVar.c;
        jscVar.f = jscVar.d;
        SecureRandom secureRandom = Utilities.b;
        jscVar.c = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        jscVar.d = hl.M(12.0f) + secureRandom.nextInt(hl.M(16.0f));
        ValueAnimator valueAnimator = jscVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
