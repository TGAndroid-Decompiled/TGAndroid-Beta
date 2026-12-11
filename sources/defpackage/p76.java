package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class p76 implements View.OnAttachStateChangeListener {
    public final LaunchActivity a;

    public p76(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    @Override
    public final void onViewAttachedToWindow(View view) {
        LaunchActivity launchActivity = this.a;
        launchActivity.getWindowManager().addCrossWindowBlurEnabledListener(launchActivity.d1);
    }

    @Override
    public final void onViewDetachedFromWindow(View view) {
        LaunchActivity launchActivity = this.a;
        launchActivity.getWindowManager().removeCrossWindowBlurEnabledListener(launchActivity.d1);
    }
}
