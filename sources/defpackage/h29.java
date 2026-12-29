package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class h29 implements Runnable {
    public final byte a;
    public final e b;

    public h29(e eVar, byte b) {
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
                eVar.presentFragment(new re9());
                return;
            case 3:
                eVar.presentFragment(new wrf());
                return;
            case 4:
                wrf.X0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 5:
                qk.q0(7, null, eVar);
                return;
            case 6:
                qk.q0(8, null, eVar);
                return;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 8:
                mob.t(1, eVar);
                return;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (v41.a(eVar)) {
                    v41.b0(eVar).I(2131623990, fj6.M0(2131742558, null), fj6.M0(2131742557, null)).j();
                    return;
                }
                return;
        }
    }
}
