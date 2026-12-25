package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class gad extends AnimatorListenerAdapter {
    public final had a;

    public gad(had hadVar) {
        this.a = hadVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        had hadVar = this.a;
        hadVar.e = hadVar.c;
        hadVar.f = hadVar.d;
        SecureRandom secureRandom = Utilities.b;
        hadVar.c = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        hadVar.d = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        ValueAnimator valueAnimator = hadVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
