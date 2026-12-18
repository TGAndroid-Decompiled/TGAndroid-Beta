package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class e9d extends AnimatorListenerAdapter {
    public final f9d a;

    public e9d(f9d f9dVar) {
        this.a = f9dVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        f9d f9dVar = this.a;
        f9dVar.e = f9dVar.c;
        f9dVar.f = f9dVar.d;
        SecureRandom secureRandom = Utilities.b;
        f9dVar.c = cm.M(12.0f) + secureRandom.nextInt(cm.M(16.0f));
        f9dVar.d = cm.M(12.0f) + secureRandom.nextInt(cm.M(16.0f));
        ValueAnimator valueAnimator = f9dVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
