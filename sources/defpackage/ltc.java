package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ltc extends AnimatorListenerAdapter {
    public final mtc a;

    public ltc(mtc mtcVar) {
        this.a = mtcVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator, boolean z) {
        mtc mtcVar = this.a;
        mtcVar.e = mtcVar.c;
        mtcVar.f = mtcVar.d;
        SecureRandom secureRandom = Utilities.b;
        mtcVar.c = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        mtcVar.d = gl.M(12.0f) + secureRandom.nextInt(gl.M(16.0f));
        ValueAnimator valueAnimator = mtcVar.b;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }
}
