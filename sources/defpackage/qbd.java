package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class qbd extends AnimatorListenerAdapter {
    public final rbd a;

    public qbd(rbd rbdVar) {
        this.a = rbdVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        rbd rbdVar = this.a;
        rbdVar.e = rbdVar.c;
        rbdVar.f = rbdVar.d;
        SecureRandom secureRandom = Utilities.b;
        rbdVar.c = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        rbdVar.d = cn.M(12.0f) + secureRandom.nextInt(cn.M(16.0f));
        ValueAnimator valueAnimator = rbdVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
