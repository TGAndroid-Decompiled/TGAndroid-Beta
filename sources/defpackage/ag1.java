package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ag1 implements tj7 {
    public final byte a;
    public final Object b;

    public ag1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        kj8 kj8Var;
        byte b = this.a;
        xj xjVar = xj.b;
        xj xjVar2 = xj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xg1) obj).X0(true);
                return;
            case 1:
                c62 c62Var = (c62) obj;
                w22 w22Var = c62Var.d;
                rj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new hr0(c62Var, i, (byte) 1));
                return;
            case 2:
                g05 g05Var = (g05) obj;
                if (i == 0) {
                    xjVar = xjVar2;
                }
                g05Var.z0(wj.j(0L, xjVar), true, false, true);
                g05Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (kj8Var = photoViewer.f0) != null && i > 0) {
                    c41.F(kj8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                if (i == 1) {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.J1 = (byte) 0;
                    profileActivity.finishFragment();
                    return;
                }
                profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.e1));
                return;
            case 6:
                i1b i1bVar = (i1b) obj;
                if (i == 0) {
                    xjVar = xjVar2;
                }
                i1bVar.t = xjVar;
                i1bVar.a(true);
                return;
            default:
                f7c f7cVar = ((l6c) obj).a;
                if (i == 0) {
                    f7cVar.S0(false);
                    return;
                } else {
                    f7cVar.finishFragment();
                    return;
                }
        }
    }
}
