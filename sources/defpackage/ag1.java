package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ag1 implements ij7 {
    public final byte a;
    public final Object b;

    public ag1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        di8 di8Var;
        byte b = this.a;
        wj wjVar = wj.b;
        wj wjVar2 = wj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xg1) obj).X0(true);
                return;
            case 1:
                c62 c62Var = (c62) obj;
                w22 w22Var = c62Var.d;
                qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new gr0(c62Var, i, (byte) 1));
                return;
            case 2:
                xz4 xz4Var = (xz4) obj;
                if (i == 0) {
                    wjVar = wjVar2;
                }
                xz4Var.z0(vj.j(0L, wjVar), true, false, true);
                xz4Var.n1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (di8Var = photoViewer.f0) != null && i > 0) {
                    b41.F(di8Var, true).j();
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
                vza vzaVar = (vza) obj;
                if (i == 0) {
                    wjVar = wjVar2;
                }
                vzaVar.t = wjVar;
                vzaVar.a(true);
                return;
            default:
                r5c r5cVar = ((x4c) obj).a;
                if (i == 0) {
                    r5cVar.S0(false);
                    return;
                } else {
                    r5cVar.finishFragment();
                    return;
                }
        }
    }
}
