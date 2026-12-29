package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class gy4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final ly4 b;

    public gy4(ly4 ly4Var, int i) {
        this.b = ly4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ly4 ly4Var = this.b;
        ValueAnimator valueAnimator = ly4Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ly4Var.g0.cancel();
            ly4Var.g0 = null;
        }
        AnimatorSet animatorSet = ly4Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ly4Var.h0.cancel();
            ly4Var.h0 = null;
        }
        nm.r(ly4Var.i0);
        ly4Var.a = true;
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
        by4 by4Var = this.b.b;
        if (this.a == 4) {
            by4Var.d -= f * 0.5f;
            by4Var.i -= f2 * 0.05f;
            return true;
        }
        by4Var.d = (f * 0.5f) + by4Var.d;
        by4Var.i = (f2 * 0.05f) + by4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        nm.i3(new fy4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
