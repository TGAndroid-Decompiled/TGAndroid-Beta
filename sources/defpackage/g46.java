package defpackage;

import android.window.OnBackInvokedCallback;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class g46 implements OnBackInvokedCallback {
    public final LaunchActivity a;

    public g46(LaunchActivity launchActivity) {
        this.a = launchActivity;
    }

    public final void onBackInvoked() {
        boolean P1 = hl.P1();
        LaunchActivity launchActivity = this.a;
        if (P1) {
            launchActivity.onBackPressed();
        } else if (!launchActivity.d0(true)) {
        } else {
            ActionBarLayout actionBarLayout = launchActivity.p0;
            if (actionBarLayout != null) {
                if (!actionBarLayout.j1) {
                    actionBarLayout.G();
                    return;
                }
                actionBarLayout.j1 = false;
                actionBarLayout.d(false);
                return;
            }
            launchActivity.onBackPressed();
        }
    }
}
