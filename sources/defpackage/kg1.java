package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class kg1 implements fl7 {
    public final byte a;
    public final Object b;

    public kg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        zk8 zk8Var;
        byte b = this.a;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hh1) obj).X0(true);
                return;
            case 1:
                l62 l62Var = (l62) obj;
                f32 f32Var = l62Var.d;
                dk.X(f32Var.N2, f32Var.k0(), f32Var.f0() + 1, new rr0(l62Var, i, (byte) 1));
                return;
            case 2:
                q15 q15Var = (q15) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                q15Var.z0(ik.j(0L, jkVar), true, false, true);
                q15Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (zk8Var = photoViewer.f0) != null && i > 0) {
                    m41.F(zk8Var, true).j();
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
                m2b m2bVar = (m2b) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                m2bVar.t = jkVar;
                m2bVar.a(true);
                return;
            default:
                f8c f8cVar = ((m7c) obj).a;
                if (i == 0) {
                    f8cVar.S0(false);
                    return;
                } else {
                    f8cVar.finishFragment();
                    return;
                }
        }
    }
}
