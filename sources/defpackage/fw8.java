package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;
public final class fw8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ProfileActivity b;

    public fw8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.a7;
                View view = profileActivity.fragmentView;
                if (view != null) {
                    view.invalidate();
                }
                profileActivity.i4(true);
                return;
            case 1:
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.i4(true);
                return;
            case 2:
                RectF rectF3 = ProfileActivity.a7;
                profileActivity.y0.setAlpha((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f));
                return;
            default:
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.o3(valueAnimator.getAnimatedFraction());
                return;
        }
    }
}
