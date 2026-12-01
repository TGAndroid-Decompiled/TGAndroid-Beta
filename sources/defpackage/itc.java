package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class itc extends AnimatorListenerAdapter {
    public final jtc a;

    public itc(jtc jtcVar) {
        this.a = jtcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        jtc jtcVar = this.a;
        jtcVar.e = jtcVar.c;
        jtcVar.f = jtcVar.d;
        SecureRandom secureRandom = Utilities.b;
        jtcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        jtcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = jtcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
