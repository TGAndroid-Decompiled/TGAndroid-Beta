package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class sdc extends ju3 {
    public final byte F;
    public final UserInfoActivity G;

    public sdc(UserInfoActivity userInfoActivity, Context context, String str, int i, kqb kqbVar) {
        super(context, str, true, false, i, kqbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.d0(true);
                return;
            case 1:
                userInfoActivity.d0(true);
                return;
            default:
                userInfoActivity.d0(true);
                userInfoActivity.h0();
                return;
        }
    }

    public sdc(UserInfoActivity userInfoActivity, Context context, String str, kqb kqbVar, byte b) {
        super(context, str, false, false, -1, kqbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
