package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class tyc extends AnimatorListenerAdapter {
    public final uyc a;

    public tyc(uyc uycVar) {
        this.a = uycVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        uyc uycVar = this.a;
        uycVar.e = uycVar.c;
        uycVar.f = uycVar.d;
        SecureRandom secureRandom = Utilities.b;
        uycVar.c = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        uycVar.d = bm.M(12.0f) + secureRandom.nextInt(bm.M(16.0f));
        ValueAnimator valueAnimator = uycVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
