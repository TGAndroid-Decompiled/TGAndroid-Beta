package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class cx4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final hx4 b;

    public cx4(hx4 hx4Var, int i) {
        this.b = hx4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        hx4 hx4Var = this.b;
        ValueAnimator valueAnimator = hx4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            hx4Var.d0.cancel();
            hx4Var.d0 = null;
        }
        AnimatorSet animatorSet = hx4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            hx4Var.e0.cancel();
            hx4Var.e0 = null;
        }
        bm.r(hx4Var.f0);
        hx4Var.a = true;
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
        xw4 xw4Var = this.b.b;
        if (this.a == 4) {
            xw4Var.d -= f * 0.5f;
            xw4Var.i -= f2 * 0.05f;
            return true;
        }
        xw4Var.d = (f * 0.5f) + xw4Var.d;
        xw4Var.i = (f2 * 0.05f) + xw4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.g3(new bx4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
