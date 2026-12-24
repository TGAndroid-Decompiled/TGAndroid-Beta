package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class kwc extends v04 {
    public final byte I;
    public final UserInfoActivity J;

    public kwc(UserInfoActivity userInfoActivity, Context context, String str, int i, h8c h8cVar) {
        super(context, str, true, false, i, h8cVar);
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

    public kwc(UserInfoActivity userInfoActivity, Context context, String str, h8c h8cVar, byte b) {
        super(context, str, false, false, -1, h8cVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
