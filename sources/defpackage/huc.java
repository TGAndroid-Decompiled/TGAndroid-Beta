package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class huc extends AnimatorListenerAdapter {
    public final iuc a;

    public huc(iuc iucVar) {
        this.a = iucVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        iuc iucVar = this.a;
        iucVar.e = iucVar.c;
        iucVar.f = iucVar.d;
        SecureRandom secureRandom = Utilities.b;
        iucVar.c = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        iucVar.d = ol.M(12.0f) + secureRandom.nextInt(ol.M(16.0f));
        ValueAnimator valueAnimator = iucVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
