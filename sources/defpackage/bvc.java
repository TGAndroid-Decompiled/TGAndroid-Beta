package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class bvc extends t04 {
    public final byte I;
    public final UserInfoActivity J;

    public bvc(UserInfoActivity userInfoActivity, Context context, String str, int i, z6c z6cVar) {
        super(context, str, true, false, i, z6cVar);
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

    public bvc(UserInfoActivity userInfoActivity, Context context, String str, z6c z6cVar, byte b) {
        super(context, str, false, false, -1, z6cVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
