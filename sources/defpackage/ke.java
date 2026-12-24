package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class ke implements vd, l98 {
    public final byte a;
    public final LaunchActivity b;

    public ke(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void a(n98 n98Var) {
        String str = LaunchActivity.G1;
        hqa.A = false;
        LaunchActivity launchActivity = this.b;
        Intent intent = launchActivity.K0;
        if (intent != null) {
            launchActivity.W(intent, launchActivity.L0, launchActivity.M0, true, null, false, true);
            launchActivity.K0 = null;
        }
        launchActivity.p0.getView().setVisibility(0);
        launchActivity.p0.V(true, true);
        ActionBarLayout actionBarLayout = launchActivity.p0;
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment != null) {
            lastFragment.setTitleOverlayText(actionBarLayout.N0, actionBarLayout.O0, actionBarLayout.P0);
        }
        if (bm.S1()) {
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
        xw7.e().k(xw7.q0, n98Var);
        try {
            vy7.n(znc.t0).Y();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void u(de deVar, int i) {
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
                    zf4.g(e, true);
                    return;
                }
            case 1:
                launchActivity.u0(new LanguageSelectActivity());
                return;
            case 2:
                launchActivity.u0(new i81());
                return;
            default:
                String str = LaunchActivity.G1;
                pk7.u1(launchActivity.P).M3(2);
                return;
        }
    }
}
