package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ew4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final jw4 b;

    public ew4(jw4 jw4Var, int i) {
        this.b = jw4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        jw4 jw4Var = this.b;
        ValueAnimator valueAnimator = jw4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            jw4Var.d0.cancel();
            jw4Var.d0 = null;
        }
        AnimatorSet animatorSet = jw4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            jw4Var.e0.cancel();
            jw4Var.e0 = null;
        }
        pl.r(jw4Var.f0);
        jw4Var.a = true;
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
        zv4 zv4Var = this.b.b;
        if (this.a == 4) {
            zv4Var.d -= f * 0.5f;
            zv4Var.i -= f2 * 0.05f;
            return true;
        }
        zv4Var.d = (f * 0.5f) + zv4Var.d;
        zv4Var.i = (f2 * 0.05f) + zv4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        pl.f3(new dw4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
