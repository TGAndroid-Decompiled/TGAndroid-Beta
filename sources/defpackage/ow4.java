package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class ow4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final tw4 b;

    public ow4(tw4 tw4Var, int i) {
        this.b = tw4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        tw4 tw4Var = this.b;
        ValueAnimator valueAnimator = tw4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            tw4Var.d0.cancel();
            tw4Var.d0 = null;
        }
        AnimatorSet animatorSet = tw4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            tw4Var.e0.cancel();
            tw4Var.e0 = null;
        }
        bm.r(tw4Var.f0);
        tw4Var.a = true;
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
        jw4 jw4Var = this.b.b;
        if (this.a == 4) {
            jw4Var.d -= f * 0.5f;
            jw4Var.i -= f2 * 0.05f;
            return true;
        }
        jw4Var.d = (f * 0.5f) + jw4Var.d;
        jw4Var.i = (f2 * 0.05f) + jw4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        bm.g3(new nw4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
