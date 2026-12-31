package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class qv4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final vv4 b;

    public qv4(vv4 vv4Var, int i) {
        this.b = vv4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        vv4 vv4Var = this.b;
        ValueAnimator valueAnimator = vv4Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            vv4Var.g0.cancel();
            vv4Var.g0 = null;
        }
        AnimatorSet animatorSet = vv4Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            vv4Var.h0.cancel();
            vv4Var.h0 = null;
        }
        pm.r(vv4Var.i0);
        vv4Var.a = true;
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
        lv4 lv4Var = this.b.b;
        if (this.a == 4) {
            lv4Var.d -= f * 0.5f;
            lv4Var.i -= f2 * 0.05f;
            return true;
        }
        lv4Var.d = (f * 0.5f) + lv4Var.d;
        lv4Var.i = (f2 * 0.05f) + lv4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        pm.i3(new pv4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
