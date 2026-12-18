package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class c89 implements Runnable {
    public final byte a;
    public final e b;

    public c89(e eVar, byte b) {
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
                eVar.presentFragment(new mk9());
                return;
            case 3:
                eVar.presentFragment(new vbd());
                return;
            case 4:
                vbd.V0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 5:
                ek.q0(7, null, eVar);
                return;
            case 6:
                ek.q0(8, null, eVar);
                return;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 8:
                cyb.s(1, eVar);
                return;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (d51.a(eVar)) {
                    d51.b0(eVar).I(2131623990, on6.M0(2131742666, null), on6.M0(2131742665, null)).j();
                    return;
                }
                return;
        }
    }
}
