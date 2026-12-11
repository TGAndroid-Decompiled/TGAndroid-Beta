package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class lb5 implements Runnable {
    public final byte a;
    public final xe5 b;

    public lb5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                if (!xe5Var.d1()) {
                    LaunchActivity launchActivity = xe5Var.X1;
                    Typeface typeface = am.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        fg5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xe5Var.J0();
                return;
            case 2:
                if (xe5Var.P2 != null && xe5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        xe5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    xe5Var.C1(1, true);
                    am.g3(xe5Var.l4, 80L);
                    xe5Var.G3 = false;
                    xe5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = xe5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    xe5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                xe5Var.J0();
                xe5Var.G0();
                xe5Var.F0();
                xe5Var.u1.setTranslationY((-xe5Var.s3.d()) + xe5Var.b.getPaddingBottom());
                xe5Var.v1.invalidate();
                xe5Var.K0();
                xe5Var.b.invalidate();
                return;
            case 5:
                xe5Var.dismiss();
                return;
            case 6:
                xe5Var.D1();
                am.g3(xe5Var.t3, 1000L);
                return;
            case 7:
                yd5 yd5Var = xe5Var.g2;
                if (yd5Var != null) {
                    yd5Var.show();
                    return;
                }
                return;
            case 8:
                xe5Var.i5 = null;
                xe5Var.y1(true);
                return;
            case 9:
                xe5Var.k1();
                return;
            default:
                li7.s1(xe5Var.j1.a).j0(null);
                return;
        }
    }
}
