package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ni5 implements Runnable {
    public final byte a;
    public final yl5 b;

    public ni5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                if (!yl5Var.e1()) {
                    LaunchActivity launchActivity = yl5Var.a2;
                    Typeface typeface = cn.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        fn5.j0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yl5Var.K0();
                return;
            case 2:
                if (yl5Var.S2 != null && yl5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        yl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    yl5Var.D1(1, true);
                    cn.h3(yl5Var.o4, 80L);
                    yl5Var.J3 = false;
                    yl5Var.K3 = true;
                    return;
                }
                return;
            case 3:
                int i = yl5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    yl5Var.H1(true, false);
                    return;
                }
                return;
            case 4:
                yl5Var.K0();
                yl5Var.H0();
                yl5Var.G0();
                yl5Var.x1.setTranslationY((-yl5Var.v3.d()) + yl5Var.b.getPaddingBottom());
                yl5Var.y1.invalidate();
                yl5Var.L0();
                yl5Var.b.invalidate();
                return;
            case 5:
                yl5Var.dismiss();
                return;
            case 6:
                yl5Var.E1();
                cn.h3(yl5Var.w3, 1000L);
                return;
            case 7:
                zk5 zk5Var = yl5Var.j2;
                if (zk5Var != null) {
                    zk5Var.show();
                    return;
                }
                return;
            case 8:
                yl5Var.l5 = null;
                yl5Var.z1(true);
                return;
            case 9:
                yl5Var.l1();
                return;
            default:
                pq7.v1(yl5Var.m1.a).j0(null);
                return;
        }
    }
}
