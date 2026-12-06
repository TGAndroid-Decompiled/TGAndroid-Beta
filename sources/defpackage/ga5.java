package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ga5 implements Runnable {
    public final byte a;
    public final td5 b;

    public ga5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                if (!td5Var.d1()) {
                    LaunchActivity launchActivity = td5Var.X1;
                    Typeface typeface = ul.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        af5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                td5Var.J0();
                return;
            case 2:
                if (td5Var.P2 != null && td5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        td5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    td5Var.C1(1, true);
                    ul.f3(td5Var.l4, 80L);
                    td5Var.G3 = false;
                    td5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = td5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    td5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                td5Var.J0();
                td5Var.G0();
                td5Var.F0();
                td5Var.u1.setTranslationY((-td5Var.s3.d()) + td5Var.b.getPaddingBottom());
                td5Var.v1.invalidate();
                td5Var.K0();
                td5Var.b.invalidate();
                return;
            case 5:
                td5Var.dismiss();
                return;
            case 6:
                td5Var.D1();
                ul.f3(td5Var.t3, 1000L);
                return;
            case 7:
                tc5 tc5Var = td5Var.g2;
                if (tc5Var != null) {
                    tc5Var.show();
                    return;
                }
                return;
            case 8:
                td5Var.i5 = null;
                td5Var.y1(true);
                return;
            case 9:
                td5Var.k1();
                return;
            default:
                qh7.s1(td5Var.j1.a).j0(null);
                return;
        }
    }
}
