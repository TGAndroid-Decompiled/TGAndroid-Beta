package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ewc extends AnimatorListenerAdapter {
    public final fwc a;

    public ewc(fwc fwcVar) {
        this.a = fwcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        fwc fwcVar = this.a;
        fwcVar.e = fwcVar.c;
        fwcVar.f = fwcVar.d;
        SecureRandom secureRandom = Utilities.b;
        fwcVar.c = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
        fwcVar.d = ul.M(12.0f) + secureRandom.nextInt(ul.M(16.0f));
        ValueAnimator valueAnimator = fwcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
