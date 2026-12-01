package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class bgc extends hv3 {
    public final byte F;
    public final UserInfoActivity G;

    public bgc(UserInfoActivity userInfoActivity, Context context, String str, int i, vsb vsbVar) {
        super(context, str, true, false, i, vsbVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.e0(true);
                return;
            case 1:
                userInfoActivity.e0(true);
                return;
            default:
                userInfoActivity.e0(true);
                userInfoActivity.i0();
                return;
        }
    }

    public bgc(UserInfoActivity userInfoActivity, Context context, String str, vsb vsbVar, byte b) {
        super(context, str, false, false, -1, vsbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
