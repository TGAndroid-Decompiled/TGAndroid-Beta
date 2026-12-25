package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class j25 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final o25 b;

    public j25(o25 o25Var, int i) {
        this.b = o25Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        o25 o25Var = this.b;
        ValueAnimator valueAnimator = o25Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            o25Var.g0.cancel();
            o25Var.g0 = null;
        }
        AnimatorSet animatorSet = o25Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            o25Var.h0.cancel();
            o25Var.h0 = null;
        }
        cn.r(o25Var.i0);
        o25Var.a = true;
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
        e25 e25Var = this.b.b;
        if (this.a == 4) {
            e25Var.d -= f * 0.5f;
            e25Var.i -= f2 * 0.05f;
            return true;
        }
        e25Var.d = (f * 0.5f) + e25Var.d;
        e25Var.i = (f2 * 0.05f) + e25Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        cn.h3(new i25(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
