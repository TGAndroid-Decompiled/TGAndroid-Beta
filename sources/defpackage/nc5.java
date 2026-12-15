package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class nc5 implements Runnable {
    public final byte a;
    public final xf5 b;

    public nc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                if (!xf5Var.d1()) {
                    LaunchActivity launchActivity = xf5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        fh5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xf5Var.J0();
                return;
            case 2:
                if (xf5Var.P2 != null && xf5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        xf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    xf5Var.C1(1, true);
                    bm.g3(xf5Var.l4, 80L);
                    xf5Var.G3 = false;
                    xf5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = xf5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    xf5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                xf5Var.J0();
                xf5Var.G0();
                xf5Var.F0();
                xf5Var.u1.setTranslationY((-xf5Var.s3.d()) + xf5Var.b.getPaddingBottom());
                xf5Var.v1.invalidate();
                xf5Var.K0();
                xf5Var.b.invalidate();
                return;
            case 5:
                xf5Var.dismiss();
                return;
            case 6:
                xf5Var.D1();
                bm.g3(xf5Var.t3, 1000L);
                return;
            case 7:
                ye5 ye5Var = xf5Var.g2;
                if (ye5Var != null) {
                    ye5Var.show();
                    return;
                }
                return;
            case 8:
                xf5Var.i5 = null;
                xf5Var.y1(true);
                return;
            case 9:
                xf5Var.k1();
                return;
            default:
                oj7.s1(xf5Var.j1.a).j0(null);
                return;
        }
    }
}
