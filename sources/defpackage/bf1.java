package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class bf1 implements lg7 {
    public final byte a;
    public final Object b;

    public bf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        af8 af8Var;
        byte b = this.a;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yf1) obj).W0(true);
                return;
            case 1:
                x42 x42Var = (x42) obj;
                s12 s12Var = x42Var.b;
                ij.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new jq0(x42Var, i, (byte) 1));
                return;
            case 2:
                lx4 lx4Var = (lx4) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                lx4Var.F0(nj.j(0L, ojVar), true, false, true);
                lx4Var.r1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).o0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                if (photoViewer.E != null && (af8Var = photoViewer.f0) != null && i > 0) {
                    e31.F(af8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
                if (i == 1) {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.J1 = (byte) 0;
                    profileActivity.finishFragment();
                    return;
                }
                profileActivity.getNotificationCenter().k(80, Long.valueOf(profileActivity.e1));
                return;
            case 6:
                pwa pwaVar = (pwa) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                pwaVar.t = ojVar;
                pwaVar.a(true);
                return;
            default:
                k2c k2cVar = ((p1c) obj).a;
                if (i == 0) {
                    k2cVar.R0(false);
                    return;
                } else {
                    k2cVar.finishFragment();
                    return;
                }
        }
    }
}
