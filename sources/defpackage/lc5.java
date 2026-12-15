package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class lc5 implements Runnable {
    public final byte a;
    public final vf5 b;

    public lc5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                if (!vf5Var.d1()) {
                    LaunchActivity launchActivity = vf5Var.X1;
                    Typeface typeface = bm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        dh5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                vf5Var.J0();
                return;
            case 2:
                if (vf5Var.P2 != null && vf5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        vf5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    vf5Var.C1(1, true);
                    bm.g3(vf5Var.l4, 80L);
                    vf5Var.G3 = false;
                    vf5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = vf5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    vf5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                vf5Var.J0();
                vf5Var.G0();
                vf5Var.F0();
                vf5Var.u1.setTranslationY((-vf5Var.s3.d()) + vf5Var.b.getPaddingBottom());
                vf5Var.v1.invalidate();
                vf5Var.K0();
                vf5Var.b.invalidate();
                return;
            case 5:
                vf5Var.dismiss();
                return;
            case 6:
                vf5Var.D1();
                bm.g3(vf5Var.t3, 1000L);
                return;
            case 7:
                we5 we5Var = vf5Var.g2;
                if (we5Var != null) {
                    we5Var.show();
                    return;
                }
                return;
            case 8:
                vf5Var.i5 = null;
                vf5Var.y1(true);
                return;
            case 9:
                vf5Var.k1();
                return;
            default:
                mj7.s1(vf5Var.j1.a).j0(null);
                return;
        }
    }
}
