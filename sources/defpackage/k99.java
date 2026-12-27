package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ThemeActivity;
public final class k99 implements Runnable {
    public final byte a;
    public final e b;

    public k99(e eVar, byte b) {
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
                eVar.presentFragment(new am9());
                return;
            case 3:
                eVar.presentFragment(new pxe());
                return;
            case 4:
                pxe.X0(eVar.getContext(), eVar.getResourceProvider());
                return;
            case 5:
                dl.q0(7, null, eVar);
                return;
            case 6:
                dl.q0(8, null, eVar);
                return;
            case 7:
                ThemeActivity themeActivity = new ThemeActivity(0);
                themeActivity.b1 = true;
                eVar.presentFragment(themeActivity);
                return;
            case 8:
                ayb.s(1, eVar);
                return;
            case 9:
                eVar.presentFragment(new PremiumPreviewFragment(0, "summarize_limit"));
                return;
            default:
                if (x51.a(eVar)) {
                    x51.b0(eVar).I(2131623990, qo6.M0(2131742593, null), qo6.M0(2131742592, null)).j();
                    return;
                }
                return;
        }
    }
}
