package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class ggc extends hv3 {
    public final byte F;
    public final UserInfoActivity G;

    public ggc(UserInfoActivity userInfoActivity, Context context, String str, int i, atb atbVar) {
        super(context, str, true, false, i, atbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.f0(true);
                return;
            case 1:
                userInfoActivity.f0(true);
                return;
            default:
                userInfoActivity.f0(true);
                userInfoActivity.j0();
                return;
        }
    }

    public ggc(UserInfoActivity userInfoActivity, Context context, String str, atb atbVar, byte b) {
        super(context, str, false, false, -1, atbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
