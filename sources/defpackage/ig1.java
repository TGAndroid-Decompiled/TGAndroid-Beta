package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ig1 implements sk7 {
    public final byte a;
    public final Object b;

    public ig1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        qk8 qk8Var;
        byte b = this.a;
        ik ikVar = ik.b;
        ik ikVar2 = ik.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fh1) obj).Y0(true);
                return;
            case 1:
                i62 i62Var = (i62) obj;
                b32 b32Var = i62Var.d;
                ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new sr0(i62Var, i, (byte) 1));
                return;
            case 2:
                q15 q15Var = (q15) obj;
                if (i == 0) {
                    ikVar = ikVar2;
                }
                q15Var.z0(hk.j(0L, ikVar), true, false, true);
                q15Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).r0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (qk8Var = photoViewer.f0) != null && i > 0) {
                    m41.F(qk8Var, true).j();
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
                h2b h2bVar = (h2b) obj;
                if (i == 0) {
                    ikVar = ikVar2;
                }
                h2bVar.t = ikVar;
                h2bVar.a(true);
                return;
            default:
                z7c z7cVar = ((g7c) obj).a;
                if (i == 0) {
                    z7cVar.T0(false);
                    return;
                } else {
                    z7cVar.finishFragment();
                    return;
                }
        }
    }
}
