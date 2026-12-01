package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ntc extends AnimatorListenerAdapter {
    public final otc a;

    public ntc(otc otcVar) {
        this.a = otcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        otc otcVar = this.a;
        otcVar.e = otcVar.c;
        otcVar.f = otcVar.d;
        SecureRandom secureRandom = Utilities.b;
        otcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        otcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = otcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
