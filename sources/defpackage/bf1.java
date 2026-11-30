package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class bf1 implements oh7 {
    public final byte a;
    public final Object b;

    public bf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        ig8 ig8Var;
        byte b = this.a;
        pj pjVar = pj.b;
        pj pjVar2 = pj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yf1) obj).W0(true);
                return;
            case 1:
                x42 x42Var = (x42) obj;
                s12 s12Var = x42Var.b;
                jj.X(s12Var.G3, s12Var.W0(), s12Var.S0() + 1, new jq0(x42Var, i, (byte) 1));
                return;
            case 2:
                gy4 gy4Var = (gy4) obj;
                if (i == 0) {
                    pjVar = pjVar2;
                }
                gy4Var.F0(oj.j(0L, pjVar), true, false, true);
                gy4Var.r1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).p0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (ig8Var = photoViewer.f0) != null && i > 0) {
                    e31.F(ig8Var, true).j();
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
                xxa xxaVar = (xxa) obj;
                if (i == 0) {
                    pjVar = pjVar2;
                }
                xxaVar.t = pjVar;
                xxaVar.a(true);
                return;
            default:
                r3c r3cVar = ((w2c) obj).a;
                if (i == 0) {
                    r3cVar.R0(false);
                    return;
                } else {
                    r3cVar.finishFragment();
                    return;
                }
        }
    }
}
