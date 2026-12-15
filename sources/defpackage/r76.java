package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.LaunchActivity;
public final class r76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final LaunchActivity b;

    public r76(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                launchActivity.v0.invalidate();
                return;
            default:
                String str2 = LaunchActivity.D1;
                launchActivity.getClass();
                launchActivity.D0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
        }
    }
}
