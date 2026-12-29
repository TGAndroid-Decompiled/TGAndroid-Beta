package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;
public final class h8f extends c6 {
    public final byte a;
    public final Object b;

    public h8f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((i8f) obj).finishFragment();
                    return;
                }
                return;
            case 1:
                if (i == 1) {
                    ((r8f) obj).dismiss();
                    return;
                }
                return;
            case 2:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i == -1) {
                    if (userInfoActivity.onBackPressed(true)) {
                        userInfoActivity.finishFragment();
                        return;
                    }
                    return;
                } else if (i == 1) {
                    userInfoActivity.p0(true);
                    return;
                } else {
                    return;
                }
            case 3:
                if (i == -1) {
                    ((xaf) obj).dismiss();
                    return;
                }
                return;
            case 4:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i == -1) {
                    usersSelectActivity.finishFragment();
                    return;
                } else if (i == 1) {
                    usersSelectActivity.k0();
                    return;
                } else {
                    return;
                }
            default:
                gvf gvfVar = (gvf) obj;
                if (i == -1) {
                    gvfVar.finishFragment();
                    return;
                } else if (i == 2) {
                    Activity parentActivity = gvfVar.getParentActivity();
                    i2 = ((e) gvfVar).currentAccount;
                    wrf.Y0(i2, gvfVar.getResourceProvider(), parentActivity);
                    return;
                } else if (i == 3) {
                    gvfVar.B0();
                    return;
                } else {
                    return;
                }
        }
    }
}
