package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class r75 implements Runnable {
    public final byte a;
    public final db5 b;

    public r75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                if (!db5Var.j1()) {
                    LaunchActivity launchActivity = db5Var.b2;
                    Typeface typeface = hm.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        mc5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                db5Var.P0();
                return;
            case 2:
                if (db5Var.T2 != null && db5Var.K3 && VoIPService.getSharedInstance() != null) {
                    try {
                        db5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    db5Var.I1(1, true);
                    hm.d3(db5Var.p4, 80L);
                    db5Var.K3 = false;
                    db5Var.L3 = true;
                    return;
                }
                return;
            case 3:
                int i = db5Var.M3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    db5Var.M1(true, false);
                    return;
                }
                return;
            case 4:
                db5Var.P0();
                db5Var.M0();
                db5Var.L0();
                db5Var.y1.setTranslationY((-db5Var.w3.d()) + db5Var.b.getPaddingBottom());
                db5Var.z1.invalidate();
                db5Var.Q0();
                db5Var.b.invalidate();
                return;
            case 5:
                db5Var.dismiss();
                return;
            case 6:
                db5Var.J1();
                hm.d3(db5Var.x3, 1000L);
                return;
            case 7:
                da5 da5Var = db5Var.k2;
                if (da5Var != null) {
                    da5Var.show();
                    return;
                }
                return;
            case 8:
                db5Var.m5 = null;
                db5Var.E1(true);
                return;
            case 9:
                db5Var.q1();
                return;
            default:
                ye7.t1(db5Var.n1.a).j0(null);
                return;
        }
    }
}
