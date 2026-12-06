package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class jw4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final ow4 b;

    public jw4(ow4 ow4Var, int i) {
        this.b = ow4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ow4 ow4Var = this.b;
        ValueAnimator valueAnimator = ow4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ow4Var.d0.cancel();
            ow4Var.d0 = null;
        }
        AnimatorSet animatorSet = ow4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ow4Var.e0.cancel();
            ow4Var.e0 = null;
        }
        ul.r(ow4Var.f0);
        ow4Var.a = true;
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
        ew4 ew4Var = this.b.b;
        if (this.a == 4) {
            ew4Var.d -= f * 0.5f;
            ew4Var.i -= f2 * 0.05f;
            return true;
        }
        ew4Var.d = (f * 0.5f) + ew4Var.d;
        ew4Var.i = (f2 * 0.05f) + ew4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        ul.f3(new iw4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
