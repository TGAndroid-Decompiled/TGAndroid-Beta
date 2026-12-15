package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class mg1 implements pl7 {
    public final byte a;
    public final Object b;

    public mg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        ql8 ql8Var;
        byte b = this.a;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ih1) obj).Y0(true);
                return;
            case 1:
                i62 i62Var = (i62) obj;
                b32 b32Var = i62Var.d;
                dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new sr0(i62Var, i, (byte) 1));
                return;
            case 2:
                e25 e25Var = (e25) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                e25Var.z0(ik.j(0L, jkVar), true, false, true);
                e25Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).r0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (ql8Var = photoViewer.f0) != null && i > 0) {
                    m41.F(ql8Var, true).j();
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
                t3b t3bVar = (t3b) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                t3bVar.t = jkVar;
                t3bVar.a(true);
                return;
            default:
                s9c s9cVar = ((z8c) obj).a;
                if (i == 0) {
                    s9cVar.T0(false);
                    return;
                } else {
                    s9cVar.finishFragment();
                    return;
                }
        }
    }
}
