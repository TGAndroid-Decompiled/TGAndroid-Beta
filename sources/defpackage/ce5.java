package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ce5 implements Runnable {
    public final byte a;
    public final og5 b;

    public ce5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                if (!og5Var.e1()) {
                    LaunchActivity launchActivity = og5Var.a2;
                    Typeface typeface = nm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        th5.j0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                og5Var.K0();
                return;
            case 2:
                if (og5Var.S2 != null && og5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        og5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    og5Var.D1(1, true);
                    nm.i3(og5Var.o4, 80L);
                    og5Var.J3 = false;
                    og5Var.K3 = true;
                    return;
                }
                return;
            case 3:
                int i = og5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    og5Var.H1(true, false);
                    return;
                }
                return;
            case 4:
                og5Var.dismiss();
                return;
            case 5:
                og5Var.E1();
                nm.i3(og5Var.w3, 1000L);
                return;
            case 6:
                sf5 sf5Var = og5Var.j2;
                if (sf5Var != null) {
                    sf5Var.show();
                    return;
                }
                return;
            case 7:
                og5Var.K0();
                og5Var.H0();
                og5Var.G0();
                og5Var.x1.setTranslationY((-og5Var.v3.d()) + og5Var.b.getPaddingBottom());
                og5Var.y1.invalidate();
                og5Var.L0();
                og5Var.b.invalidate();
                return;
            case 8:
                mk7.w1(og5Var.m1.a).k0(null);
                return;
            case 9:
                og5Var.l1();
                return;
            default:
                og5Var.l5 = null;
                og5Var.z1(true);
                return;
        }
    }
}
