package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ci1 implements js7 {
    public final byte a;
    public final Object b;

    public ci1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        ys8 ys8Var;
        byte b = this.a;
        kl klVar = kl.b;
        kl klVar2 = kl.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yi1) obj).f1(true);
                return;
            case 1:
                f82 f82Var = (f82) obj;
                y42 y42Var = f82Var.d;
                el.X(y42Var.Q2, y42Var.j0(), y42Var.e0() + 1, new ht0(f82Var, i, (byte) 1));
                return;
            case 2:
                r75 r75Var = (r75) obj;
                if (i == 0) {
                    klVar = klVar2;
                }
                r75Var.A0(jl.j(0L, klVar), true, false, true);
                r75Var.q1.setText("");
                return;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (ys8Var = photoViewer.i0) != null && i > 0) {
                    b61.F(ys8Var, true).j();
                    return;
                }
                return;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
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
                scb scbVar = (scb) obj;
                if (i == 0) {
                    klVar = klVar2;
                }
                scbVar.t = klVar;
                scbVar.a(true);
                return;
            default:
                gjc gjcVar = ((nic) obj).a;
                if (i == 0) {
                    gjcVar.a1(false);
                    return;
                } else {
                    gjcVar.finishFragment();
                    return;
                }
        }
    }
}
