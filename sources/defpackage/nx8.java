package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.ThemeActivity;
public final class nx8 implements Runnable {
    public final byte a;
    public final e b;

    public nx8(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new x71());
                return;
            case 1:
                eVar.presentFragment(new x71());
                return;
            case 2:
                eVar.presentFragment(new za3());
                return;
            case 3:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                return;
            case 4:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 5:
                eVar.presentFragment(new DataAutoDownloadActivity(0));
                return;
            case 6:
                eVar.presentFragment(new DataAutoDownloadActivity(1));
                return;
            case 7:
                eVar.presentFragment(new DataAutoDownloadActivity(2));
                return;
            case 8:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 9:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 10:
                dq8 dq8Var = new dq8(eVar, 3, false);
                dq8Var.A0();
                eVar.showDialog(dq8Var);
                return;
            case 11:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 12:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 13:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 14:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 15:
                eVar.presentFragment(new NotificationsCustomSettingsActivity(0, new ArrayList(), null, true));
                return;
            case 16:
                eVar.presentFragment(new ProxyListActivity());
                return;
            case 17:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 18:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 19:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 20:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 21:
                dq8 dq8Var2 = new dq8(eVar, 4, false);
                dq8Var2.A0();
                eVar.showDialog(dq8Var2);
                return;
            case 22:
                eVar.presentFragment(new ywc());
                return;
            case 23:
                ywc.N0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 24:
                qj.q0(7, null, eVar);
                return;
            case 25:
                qj.q0(8, null, eVar);
                return;
            case 26:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.V0 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 27:
                dn9.o(1, eVar);
                return;
            case 28:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (b41.a(eVar)) {
                    b41.b0(eVar).I(2131623990, pf6.M0(2131742787, null), pf6.M0(2131742786, null)).j();
                    return;
                }
                return;
        }
    }
}
