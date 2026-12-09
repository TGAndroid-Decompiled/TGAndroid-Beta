package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class fx8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ProfileActivity b;

    public fx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                profileActivity.y3(valueAnimator.getAnimatedFraction());
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                View view = profileActivity.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
                profileActivity.s4(true);
                return;
            case 2:
                RectF rectF3 = ProfileActivity.s7;
                profileActivity.s4(true);
                return;
            case 3:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.K5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileActivity.D1();
                return;
            default:
                RectF rectF5 = ProfileActivity.s7;
                profileActivity.y0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                return;
        }
    }
}
