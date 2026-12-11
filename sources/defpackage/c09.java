package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class c09 implements Runnable {
    public final byte a;
    public final e b;

    public c09(e eVar, byte b) {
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
                eVar.presentFragment(new jc9());
                return;
            case 3:
                eVar.presentFragment(new hzc());
                return;
            case 4:
                hzc.O0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 5:
                ck.q0(7, null, eVar);
                return;
            case 6:
                ck.q0(8, null, eVar);
                return;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.U0 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 8:
                gp9.o(1, eVar);
                return;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (m41.a(eVar)) {
                    m41.b0(eVar).I(2131623990, jh6.M0(2131742720, null), jh6.M0(2131742719, null)).j();
                    return;
                }
                return;
        }
    }
}
