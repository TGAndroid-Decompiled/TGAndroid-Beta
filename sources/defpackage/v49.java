package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class v49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ProfileActivity b;

    public v49(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.v7;
                profileActivity.G3(valueAnimator.getAnimatedFraction());
                return;
            case 1:
                RectF rectF2 = ProfileActivity.v7;
                View view = profileActivity.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
                profileActivity.A4(true);
                return;
            case 2:
                RectF rectF3 = ProfileActivity.v7;
                profileActivity.A4(true);
                return;
            case 3:
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.N5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileActivity.L1();
                return;
            default:
                RectF rectF5 = ProfileActivity.v7;
                profileActivity.B0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                return;
        }
    }
}
