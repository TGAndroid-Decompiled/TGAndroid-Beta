package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class mw4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final rw4 b;

    public mw4(rw4 rw4Var, int i) {
        this.b = rw4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        rw4 rw4Var = this.b;
        ValueAnimator valueAnimator = rw4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            rw4Var.d0.cancel();
            rw4Var.d0 = null;
        }
        AnimatorSet animatorSet = rw4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            rw4Var.e0.cancel();
            rw4Var.e0 = null;
        }
        am.r(rw4Var.f0);
        rw4Var.a = true;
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
        hw4 hw4Var = this.b.b;
        if (this.a == 4) {
            hw4Var.d -= f * 0.5f;
            hw4Var.i -= f2 * 0.05f;
            return true;
        }
        hw4Var.d = (f * 0.5f) + hw4Var.d;
        hw4Var.i = (f2 * 0.05f) + hw4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        am.g3(new lw4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
