package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
public final class fu4 implements GestureDetector.OnGestureListener {
    public final byte a;
    public final ku4 b;

    public fu4(ku4 ku4Var, int i) {
        this.b = ku4Var;
        this.a = i;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        ku4 ku4Var = this.b;
        ValueAnimator valueAnimator = ku4Var.d0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ku4Var.d0.cancel();
            ku4Var.d0 = null;
        }
        AnimatorSet animatorSet = ku4Var.e0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            ku4Var.e0.cancel();
            ku4Var.e0 = null;
        }
        hl.r(ku4Var.f0);
        ku4Var.a = true;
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
        au4 au4Var = this.b.b;
        if (this.a == 4) {
            au4Var.d -= f * 0.5f;
            au4Var.i -= f2 * 0.05f;
            return true;
        }
        au4Var.d = (f * 0.5f) + au4Var.d;
        au4Var.i = (f2 * 0.05f) + au4Var.i;
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        hl.e3(new eu4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
