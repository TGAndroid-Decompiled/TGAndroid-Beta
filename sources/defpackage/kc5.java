package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class kc5 implements Runnable {
    public final byte a;
    public final uf5 b;

    public kc5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                if (!uf5Var.d1()) {
                    LaunchActivity launchActivity = uf5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        ch5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                uf5Var.J0();
                return;
            case 2:
                if (uf5Var.P2 != null && uf5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        uf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    uf5Var.C1(1, true);
                    bm.g3(uf5Var.l4, 80L);
                    uf5Var.G3 = false;
                    uf5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = uf5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    uf5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                uf5Var.J0();
                uf5Var.G0();
                uf5Var.F0();
                uf5Var.u1.setTranslationY((-uf5Var.s3.d()) + uf5Var.b.getPaddingBottom());
                uf5Var.v1.invalidate();
                uf5Var.K0();
                uf5Var.b.invalidate();
                return;
            case 5:
                uf5Var.dismiss();
                return;
            case 6:
                uf5Var.D1();
                bm.g3(uf5Var.t3, 1000L);
                return;
            case 7:
                ve5 ve5Var = uf5Var.g2;
                if (ve5Var != null) {
                    ve5Var.show();
                    return;
                }
                return;
            case 8:
                uf5Var.i5 = null;
                uf5Var.y1(true);
                return;
            case 9:
                uf5Var.k1();
                return;
            default:
                lj7.s1(uf5Var.j1.a).j0(null);
                return;
        }
    }
}
