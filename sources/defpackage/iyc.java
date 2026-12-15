package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class iyc extends AnimatorListenerAdapter {
    public final jyc a;

    public iyc(jyc jycVar) {
        this.a = jycVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        jyc jycVar = this.a;
        jycVar.e = jycVar.c;
        jycVar.f = jycVar.d;
        SecureRandom secureRandom = Utilities.b;
        jycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        jycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = jycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
