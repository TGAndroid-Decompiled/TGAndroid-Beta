package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class s95 implements Runnable {
    public final byte a;
    public final fd5 b;

    public s95(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                if (!fd5Var.d1()) {
                    LaunchActivity launchActivity = fd5Var.X1;
                    Typeface typeface = pl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        ne5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                fd5Var.J0();
                return;
            case 2:
                if (fd5Var.P2 != null && fd5Var.G3 && VoIPService.getSharedInstance() != null) {
                    try {
                        fd5Var.r1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    fd5Var.C1(1, true);
                    pl.f3(fd5Var.l4, 80L);
                    fd5Var.G3 = false;
                    fd5Var.H3 = true;
                    return;
                }
                return;
            case 3:
                int i = fd5Var.I3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    fd5Var.G1(true, false);
                    return;
                }
                return;
            case 4:
                fd5Var.J0();
                fd5Var.G0();
                fd5Var.F0();
                fd5Var.u1.setTranslationY((-fd5Var.s3.d()) + fd5Var.b.getPaddingBottom());
                fd5Var.v1.invalidate();
                fd5Var.K0();
                fd5Var.b.invalidate();
                return;
            case 5:
                fd5Var.dismiss();
                return;
            case 6:
                fd5Var.D1();
                pl.f3(fd5Var.t3, 1000L);
                return;
            case 7:
                fc5 fc5Var = fd5Var.g2;
                if (fc5Var != null) {
                    fc5Var.show();
                    return;
                }
                return;
            case 8:
                fd5Var.i5 = null;
                fd5Var.y1(true);
                return;
            case 9:
                fd5Var.k1();
                return;
            default:
                ah7.s1(fd5Var.j1.a).j0(null);
                return;
        }
    }
}
