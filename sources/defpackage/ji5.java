package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class ji5 implements Runnable {
    public final byte a;
    public final ul5 b;

    public ji5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                if (!ul5Var.e1()) {
                    LaunchActivity launchActivity = ul5Var.a2;
                    Typeface typeface = cn.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        bn5.j0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ul5Var.K0();
                return;
            case 2:
                if (ul5Var.S2 != null && ul5Var.J3 && VoIPService.getSharedInstance() != null) {
                    try {
                        ul5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ul5Var.D1(1, true);
                    cn.h3(ul5Var.o4, 80L);
                    ul5Var.J3 = false;
                    ul5Var.K3 = true;
                    return;
                }
                return;
            case 3:
                int i = ul5Var.L3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    ul5Var.H1(true, false);
                    return;
                }
                return;
            case 4:
                ul5Var.K0();
                ul5Var.H0();
                ul5Var.G0();
                ul5Var.x1.setTranslationY((-ul5Var.v3.d()) + ul5Var.b.getPaddingBottom());
                ul5Var.y1.invalidate();
                ul5Var.L0();
                ul5Var.b.invalidate();
                return;
            case 5:
                ul5Var.dismiss();
                return;
            case 6:
                ul5Var.E1();
                cn.h3(ul5Var.w3, 1000L);
                return;
            case 7:
                vk5 vk5Var = ul5Var.j2;
                if (vk5Var != null) {
                    vk5Var.show();
                    return;
                }
                return;
            case 8:
                ul5Var.l5 = null;
                ul5Var.z1(true);
                return;
            case 9:
                ul5Var.l1();
                return;
            default:
                cq7.w1(ul5Var.m1.a).k0(null);
                return;
        }
    }
}
