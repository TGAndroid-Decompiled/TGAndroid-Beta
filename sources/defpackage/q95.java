package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class q95 implements Runnable {
    public final byte a;
    public final dd5 b;

    public q95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                if (!dd5Var.d1()) {
                    LaunchActivity launchActivity = dd5Var.X1;
                    Typeface typeface = ol.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        le5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                dd5Var.J0();
                return;
            case 2:
                if (dd5Var.P2 != null && dd5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        dd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    dd5Var.C1(1, true);
                    ol.e3(dd5Var.l4, 80L);
                    dd5Var.G3 = false;
                    dd5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = dd5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    dd5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                dd5Var.J0();
                dd5Var.G0();
                dd5Var.F0();
                dd5Var.u1.setTranslationY((-dd5Var.s3.d()) + dd5Var.b.getPaddingBottom());
                dd5Var.v1.invalidate();
                dd5Var.K0();
                dd5Var.b.invalidate();
                return;
            case 5:
                dd5Var.dismiss();
                return;
            case 6:
                dd5Var.D1();
                ol.e3(dd5Var.t3, 1000L);
                return;
            case 7:
                dc5 dc5Var = dd5Var.g2;
                if (dc5Var != null) {
                    dc5Var.show();
                    return;
                }
                return;
            case 8:
                dd5Var.i5 = null;
                dd5Var.y1(true);
                return;
            case 9:
                dd5Var.k1();
                return;
            default:
                yg7.s1(dd5Var.j1.a).j0(null);
                return;
        }
    }
}
