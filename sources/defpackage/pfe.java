package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class pfe extends q04 {
    public final byte I;
    public final UserInfoActivity J;

    public pfe(UserInfoActivity userInfoActivity, Context context, String str, int i, krd krdVar) {
        super(context, str, true, false, i, krdVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.n0(true);
                return;
            case 1:
                userInfoActivity.n0(true);
                return;
            default:
                userInfoActivity.n0(true);
                userInfoActivity.r0();
                return;
        }
    }

    public pfe(UserInfoActivity userInfoActivity, Context context, String str, krd krdVar, byte b) {
        super(context, str, false, false, -1, krdVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
