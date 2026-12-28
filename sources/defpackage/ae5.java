package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ae5 implements Runnable {
    public final byte a;
    public final mg5 b;

    public ae5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                if (!mg5Var.e1()) {
                    LaunchActivity launchActivity = mg5Var.a2;
                    Typeface typeface = nm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        rh5.j0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mg5Var.K0();
                return;
            case 2:
                if (mg5Var.S2 != null && mg5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        mg5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    mg5Var.D1(1, true);
                    nm.i3(mg5Var.o4, 80L);
                    mg5Var.J3 = false;
                    mg5Var.K3 = true;
                    return;
                }
                return;
            case 3:
                int i = mg5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    mg5Var.H1(true, false);
                    return;
                }
                return;
            case 4:
                mg5Var.dismiss();
                return;
            case 5:
                mg5Var.E1();
                nm.i3(mg5Var.w3, 1000L);
                return;
            case 6:
                qf5 qf5Var = mg5Var.j2;
                if (qf5Var != null) {
                    qf5Var.show();
                    return;
                }
                return;
            case 7:
                mg5Var.K0();
                mg5Var.H0();
                mg5Var.G0();
                mg5Var.x1.setTranslationY((-mg5Var.v3.d()) + mg5Var.b.getPaddingBottom());
                mg5Var.y1.invalidate();
                mg5Var.L0();
                mg5Var.b.invalidate();
                return;
            case 8:
                gj7.w1(mg5Var.m1.a).k0(null);
                return;
            case 9:
                mg5Var.l1();
                return;
            default:
                mg5Var.l5 = null;
                mg5Var.z1(true);
                return;
        }
    }
}
