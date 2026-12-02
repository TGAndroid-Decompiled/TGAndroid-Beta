package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class r95 implements Runnable {
    public final byte a;
    public final ed5 b;

    public r95(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                if (!ed5Var.d1()) {
                    LaunchActivity launchActivity = ed5Var.X1;
                    Typeface typeface = ol.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        me5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ed5Var.J0();
                return;
            case 2:
                if (ed5Var.P2 != null && ed5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        ed5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ed5Var.C1(1, true);
                    ol.e3(ed5Var.l4, 80L);
                    ed5Var.G3 = false;
                    ed5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = ed5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    ed5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                ed5Var.J0();
                ed5Var.G0();
                ed5Var.F0();
                ed5Var.u1.setTranslationY((-ed5Var.s3.d()) + ed5Var.b.getPaddingBottom());
                ed5Var.v1.invalidate();
                ed5Var.K0();
                ed5Var.b.invalidate();
                return;
            case 5:
                ed5Var.dismiss();
                return;
            case 6:
                ed5Var.D1();
                ol.e3(ed5Var.t3, 1000L);
                return;
            case 7:
                ec5 ec5Var = ed5Var.g2;
                if (ec5Var != null) {
                    ec5Var.show();
                    return;
                }
                return;
            case 8:
                ed5Var.i5 = null;
                ed5Var.y1(true);
                return;
            case 9:
                ed5Var.k1();
                return;
            default:
                zg7.s1(ed5Var.j1.a).j0(null);
                return;
        }
    }
}
