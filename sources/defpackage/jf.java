package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class jf implements te, e58 {
    public final byte a;
    public final LaunchActivity b;

    public jf(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void c(g58 g58Var) {
        String str = LaunchActivity.I1;
        oia.A = false;
        LaunchActivity launchActivity = this.b;
        Intent intent = launchActivity.N0;
        if (intent != null) {
            launchActivity.W(intent, launchActivity.O0, launchActivity.P0, true, null, false, true);
            launchActivity.N0 = null;
        }
        launchActivity.s0.getView().setVisibility(0);
        launchActivity.s0.W(true, true);
        ActionBarLayout actionBarLayout = launchActivity.s0;
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment != null) {
            lastFragment.setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, actionBarLayout.S0);
        }
        if (pm.S1()) {
            ActionBarLayout actionBarLayout2 = launchActivity.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.W(true, true);
                if (launchActivity.t0.getView().getVisibility() == 4) {
                    launchActivity.t0.getView().setVisibility(0);
                }
            }
            ActionBarLayout actionBarLayout3 = launchActivity.u0;
            if (actionBarLayout3 != null) {
                actionBarLayout3.W(true, true);
                launchActivity.u0.getView().setVisibility(0);
            }
        }
        ws7.e().k(ws7.q0, g58Var);
        try {
            vu7.o(zhf.w0).b0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    launchActivity.startActivity(intent);
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 1:
                launchActivity.u0(new h81());
                return;
            case 2:
                launchActivity.u0(new LanguageSelectActivity());
                return;
            default:
                String str = LaunchActivity.I1;
                gg7.w1(launchActivity.S).O3(2);
                return;
        }
    }
}
