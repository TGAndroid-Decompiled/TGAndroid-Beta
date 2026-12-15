package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class ke implements vd, r78 {
    public final byte a;
    public final LaunchActivity b;

    public ke(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void b(t78 t78Var) {
        String str = LaunchActivity.D1;
        goa.B = false;
        LaunchActivity launchActivity = this.b;
        Intent intent = launchActivity.K0;
        if (intent != null) {
            launchActivity.V(intent, launchActivity.L0, launchActivity.M0, true, null, false, true);
            launchActivity.K0 = null;
        }
        launchActivity.p0.getView().setVisibility(0);
        launchActivity.p0.V(true, true);
        ActionBarLayout actionBarLayout = launchActivity.p0;
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment != null) {
            lastFragment.setTitleOverlayText(actionBarLayout.N0, actionBarLayout.O0, actionBarLayout.P0);
        }
        if (bm.R1()) {
            ActionBarLayout actionBarLayout2 = launchActivity.q0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.V(true, true);
                if (launchActivity.q0.getView().getVisibility() == 4) {
                    launchActivity.q0.getView().setVisibility(0);
                }
            }
            ActionBarLayout actionBarLayout3 = launchActivity.r0;
            if (actionBarLayout3 != null) {
                actionBarLayout3.V(true, true);
                launchActivity.r0.getView().setVisibility(0);
            }
        }
        rv7.e().k(rv7.q0, t78Var);
        try {
            px7.n(dlc.t0).Y();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void o(de deVar, int i) {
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
                    bg4.g(e, true);
                    return;
                }
            case 1:
                launchActivity.t0(new LanguageSelectActivity());
                return;
            case 2:
                launchActivity.t0(new l81());
                return;
            default:
                String str = LaunchActivity.D1;
                lj7.s1(launchActivity.P).K3(2);
                return;
        }
    }
}
