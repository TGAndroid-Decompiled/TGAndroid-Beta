package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class gg1 implements zj7 {
    public final byte a;
    public final Object b;

    public gg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        sj8 sj8Var;
        byte b = this.a;
        dk dkVar = dk.b;
        dk dkVar2 = dk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dh1) obj).X0(true);
                return;
            case 1:
                h62 h62Var = (h62) obj;
                b32 b32Var = h62Var.d;
                xj.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new mr0(h62Var, i, (byte) 1));
                return;
            case 2:
                m05 m05Var = (m05) obj;
                if (i == 0) {
                    dkVar = dkVar2;
                }
                m05Var.z0(ck.j(0L, dkVar), true, false, true);
                m05Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (sj8Var = photoViewer.f0) != null && i > 0) {
                    h41.F(sj8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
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
                r1b r1bVar = (r1b) obj;
                if (i == 0) {
                    dkVar = dkVar2;
                }
                r1bVar.t = dkVar;
                r1bVar.a(true);
                return;
            default:
                l7c l7cVar = ((s6c) obj).a;
                if (i == 0) {
                    l7cVar.S0(false);
                    return;
                } else {
                    l7cVar.finishFragment();
                    return;
                }
        }
    }
}
