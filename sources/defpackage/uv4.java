package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class uv4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final zv4 b;

    public uv4(zv4 zv4Var, int i) {
        this.b = zv4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        zv4 zv4Var = this.b;
        ValueAnimator valueAnimator = zv4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            zv4Var.d0.cancel();
            zv4Var.d0 = null;
        }
        AnimatorSet animatorSet = zv4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            zv4Var.e0.cancel();
            zv4Var.e0 = null;
        }
        ol.r(zv4Var.f0);
        zv4Var.a = true;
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
        pv4 pv4Var = this.b.b;
        if (this.a == 4) {
            pv4Var.d -= f * 0.5f;
            pv4Var.i -= f2 * 0.05f;
            return true;
        }
        pv4Var.d = (f * 0.5f) + pv4Var.d;
        pv4Var.i = (f2 * 0.05f) + pv4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        ol.e3(new tv4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
