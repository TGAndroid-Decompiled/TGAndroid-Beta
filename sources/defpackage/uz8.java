package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class uz8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ProfileActivity b;

    public uz8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.g7;
                profileActivity.B3(valueAnimator.getAnimatedFraction());
                return;
            case 1:
                RectF rectF2 = ProfileActivity.g7;
                View view = profileActivity.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
                profileActivity.v4(true);
                return;
            case 2:
                RectF rectF3 = ProfileActivity.g7;
                profileActivity.v4(true);
                return;
            default:
                RectF rectF4 = ProfileActivity.g7;
                profileActivity.y0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                return;
        }
    }
}
