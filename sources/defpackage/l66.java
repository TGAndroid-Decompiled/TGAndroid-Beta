package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class l66 implements View.OnAttachStateChangeListener {
    public final LaunchActivity a;

    public l66(LaunchActivity launchActivity) {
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
