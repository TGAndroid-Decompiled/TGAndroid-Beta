package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ex4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final jx4 b;

    public ex4(jx4 jx4Var, int i) {
        this.b = jx4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        jx4 jx4Var = this.b;
        ValueAnimator valueAnimator = jx4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            jx4Var.d0.cancel();
            jx4Var.d0 = null;
        }
        AnimatorSet animatorSet = jx4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            jx4Var.e0.cancel();
            jx4Var.e0 = null;
        }
        bm.r(jx4Var.f0);
        jx4Var.a = true;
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
        zw4 zw4Var = this.b.b;
        if (this.a == 4) {
            zw4Var.d -= f * 0.5f;
            zw4Var.i -= f2 * 0.05f;
            return true;
        }
        zw4Var.d = (f * 0.5f) + zw4Var.d;
        zw4Var.i = (f2 * 0.05f) + zw4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.g3(new dx4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
