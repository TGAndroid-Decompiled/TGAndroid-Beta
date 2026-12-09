package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class m09 implements Runnable {
    public final byte a;
    public final e b;

    public m09(e eVar, byte b) {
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
                eVar.presentFragment(new sc9());
                return;
            case 2:
                eVar.presentFragment(new ozc());
                return;
            case 3:
                ozc.N0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 4:
                dk.q0(7, null, eVar);
                return;
            case 5:
                dk.q0(8, null, eVar);
                return;
            case 6:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 7:
                op9.o(1, eVar);
                return;
            case 8:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(2131623990, kh6.M0(2131742734, null), kh6.M0(2131742733, null)).j();
                    return;
                }
                return;
        }
    }
}
