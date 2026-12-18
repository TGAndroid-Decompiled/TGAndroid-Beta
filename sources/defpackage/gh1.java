package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class gh1 implements lr7 {
    public final byte a;
    public final Object b;

    public gh1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        ls8 ls8Var;
        byte b = this.a;
        kk kkVar = kk.b;
        kk kkVar2 = kk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ci1) obj).f1(true);
                return;
            case 1:
                k72 k72Var = (k72) obj;
                d42 d42Var = k72Var.d;
                ek.X(d42Var.Q2, d42Var.j0(), d42Var.e0() + 1, new is0(k72Var, i, (byte) 1));
                return;
            case 2:
                l65 l65Var = (l65) obj;
                if (i == 0) {
                    kkVar = kkVar2;
                }
                l65Var.y0(jk.j(0L, kkVar), true, false, true);
                l65Var.q1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).x0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (ls8Var = photoViewer.i0) != null && i > 0) {
                    d51.F(ls8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                if (i == 1) {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.M1 = (byte) 0;
                    profileActivity.finishFragment();
                    return;
                }
                profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.h1));
                return;
            case 6:
                ubb ubbVar = (ubb) obj;
                if (i == 0) {
                    kkVar = kkVar2;
                }
                ubbVar.t = kkVar;
                ubbVar.a(true);
                return;
            default:
                lic licVar = ((shc) obj).a;
                if (i == 0) {
                    licVar.a1(false);
                    return;
                } else {
                    licVar.finishFragment();
                    return;
                }
        }
    }
}
