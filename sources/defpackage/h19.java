package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class h19 implements Runnable {
    public final byte a;
    public final e b;

    public h19(e eVar, byte b) {
        this.a = b;
        this.b = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 1:
                eVar.presentFragment(new DataSettingsActivity());
                return;
            case 2:
                eVar.presentFragment(new od9());
                return;
            case 3:
                eVar.presentFragment(new i1d());
                return;
            case 4:
                i1d.O0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 5:
                dk.q0(7, null, eVar);
                return;
            case 6:
                dk.q0(8, null, eVar);
                return;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.Y0 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 8:
                ps9.n(1, eVar);
                return;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(2131623990, hi6.M0(2131742703, null), hi6.M0(2131742702, null)).j();
                    return;
                }
                return;
        }
    }
}
