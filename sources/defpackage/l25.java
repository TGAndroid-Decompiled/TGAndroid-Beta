package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class l25 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final q25 b;

    public l25(q25 q25Var, int i) {
        this.b = q25Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        q25 q25Var = this.b;
        ValueAnimator valueAnimator = q25Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            q25Var.g0.cancel();
            q25Var.g0 = null;
        }
        AnimatorSet animatorSet = q25Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            q25Var.h0.cancel();
            q25Var.h0 = null;
        }
        cn.r(q25Var.i0);
        q25Var.a = true;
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
        g25 g25Var = this.b.b;
        if (this.a == 4) {
            g25Var.d -= f * 0.5f;
            g25Var.i -= f2 * 0.05f;
            return true;
        }
        g25Var.d = (f * 0.5f) + g25Var.d;
        g25Var.i = (f2 * 0.05f) + g25Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        cn.h3(new k25(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
