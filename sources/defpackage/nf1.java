package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class nf1 implements oi7 {
    public final byte a;
    public final Object b;

    public nf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        jh8 jh8Var;
        byte b = this.a;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kg1) obj).W0(true);
                return;
            case 1:
                p52 p52Var = (p52) obj;
                j22 j22Var = p52Var.d;
                ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + 1, new uq0(p52Var, i, (byte) 1));
                return;
            case 2:
                cz4 cz4Var = (cz4) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                cz4Var.z0(nj.j(0L, ojVar), true, false, true);
                cz4Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).p0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (jh8Var = photoViewer.f0) != null && i > 0) {
                    p31.F(jh8Var, true).j();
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
                yya yyaVar = (yya) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                yyaVar.t = ojVar;
                yyaVar.a(true);
                return;
            default:
                t4c t4cVar = ((z3c) obj).a;
                if (i == 0) {
                    t4cVar.R0(false);
                    return;
                } else {
                    t4cVar.finishFragment();
                    return;
                }
        }
    }
}
