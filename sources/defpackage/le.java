package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
public final class le implements wd, ke8 {
    public final byte a;
    public final LaunchActivity b;

    public le(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void b(me8 me8Var) {
        String str = LaunchActivity.G1;
        hwa.B = false;
        LaunchActivity launchActivity = this.b;
        Intent intent = launchActivity.N0;
        if (intent != null) {
            launchActivity.V(intent, launchActivity.O0, launchActivity.P0, true, null, false, true);
            launchActivity.N0 = null;
        }
        launchActivity.s0.getView().setVisibility(0);
        launchActivity.s0.V(true, true);
        ActionBarLayout actionBarLayout = launchActivity.s0;
        e lastFragment = actionBarLayout.getLastFragment();
        if (lastFragment != null) {
            lastFragment.setTitleOverlayText(actionBarLayout.Q0, actionBarLayout.R0, actionBarLayout.S0);
        }
        if (cm.R1()) {
            ActionBarLayout actionBarLayout2 = launchActivity.t0;
            if (actionBarLayout2 != null) {
                actionBarLayout2.V(true, true);
                if (launchActivity.t0.getView().getVisibility() == 4) {
                    launchActivity.t0.getView().setVisibility(0);
                }
            }
            ActionBarLayout actionBarLayout3 = launchActivity.u0;
            if (actionBarLayout3 != null) {
                actionBarLayout3.V(true, true);
                launchActivity.u0.getView().setVisibility(0);
            }
        }
        v18.e().k(v18.q0, me8Var);
        try {
            t38.n(ztc.w0).Y();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                    pj4.g(e, true);
                    return;
                }
            case 1:
                launchActivity.t0(new LanguageSelectActivity());
                return;
            case 2:
                launchActivity.t0(new c91());
                return;
            default:
                String str = LaunchActivity.G1;
                ep7.s1(launchActivity.S).K3(2);
                return;
        }
    }
}
