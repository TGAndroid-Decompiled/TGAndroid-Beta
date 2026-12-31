package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class cif extends zv3 {
    public final byte I;
    public final UserInfoActivity J;

    public cif(UserInfoActivity userInfoActivity, Context context, String str, int i, wue wueVar) {
        super(context, str, true, false, i, wueVar);
        this.I = (byte) 2;
        this.J = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        UserInfoActivity userInfoActivity = this.J;
        switch (b) {
            case 0:
                userInfoActivity.m0(true);
                return;
            case 1:
                userInfoActivity.m0(true);
                return;
            default:
                userInfoActivity.m0(true);
                userInfoActivity.q0();
                return;
        }
    }

    public cif(UserInfoActivity userInfoActivity, Context context, String str, wue wueVar, byte b) {
        super(context, str, false, false, -1, wueVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
