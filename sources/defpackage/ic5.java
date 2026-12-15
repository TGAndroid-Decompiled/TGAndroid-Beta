package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ic5 implements Runnable {
    public final byte a;
    public final sf5 b;

    public ic5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                if (!sf5Var.d1()) {
                    LaunchActivity launchActivity = sf5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        ah5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                sf5Var.J0();
                return;
            case 2:
                if (sf5Var.P2 != null && sf5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        sf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    sf5Var.C1(1, true);
                    bm.g3(sf5Var.l4, 80L);
                    sf5Var.G3 = false;
                    sf5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = sf5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    sf5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                sf5Var.J0();
                sf5Var.G0();
                sf5Var.F0();
                sf5Var.u1.setTranslationY((-sf5Var.s3.d()) + sf5Var.b.getPaddingBottom());
                sf5Var.v1.invalidate();
                sf5Var.K0();
                sf5Var.b.invalidate();
                return;
            case 5:
                sf5Var.dismiss();
                return;
            case 6:
                sf5Var.D1();
                bm.g3(sf5Var.t3, 1000L);
                return;
            case 7:
                te5 te5Var = sf5Var.g2;
                if (te5Var != null) {
                    te5Var.show();
                    return;
                }
                return;
            case 8:
                sf5Var.i5 = null;
                sf5Var.y1(true);
                return;
            case 9:
                sf5Var.k1();
                return;
            default:
                ij7.s1(sf5Var.j1.a).j0(null);
                return;
        }
    }
}
