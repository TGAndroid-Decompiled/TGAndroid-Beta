package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ryc extends AnimatorListenerAdapter {
    public final syc a;

    public ryc(syc sycVar) {
        this.a = sycVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        syc sycVar = this.a;
        sycVar.e = sycVar.c;
        sycVar.f = sycVar.d;
        SecureRandom secureRandom = Utilities.b;
        sycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        sycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = sycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
