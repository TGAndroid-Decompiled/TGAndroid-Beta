package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class f25 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final k25 b;

    public f25(k25 k25Var, int i) {
        this.b = k25Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        k25 k25Var = this.b;
        ValueAnimator valueAnimator = k25Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            k25Var.g0.cancel();
            k25Var.g0 = null;
        }
        AnimatorSet animatorSet = k25Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            k25Var.h0.cancel();
            k25Var.h0 = null;
        }
        an.r(k25Var.i0);
        k25Var.a = true;
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        this.b.g();
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a25 a25Var = this.b.b;
        if (this.a == 4) {
            a25Var.d -= f * 0.5f;
            a25Var.i -= f2 * 0.05f;
            return true;
        }
        a25Var.d = (f * 0.5f) + a25Var.d;
        a25Var.i = (f2 * 0.05f) + a25Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        an.i3(new e25(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
