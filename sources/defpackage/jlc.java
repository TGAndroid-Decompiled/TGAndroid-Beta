package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class jlc extends ax3 {
    public final byte F;
    public final UserInfoActivity G;

    public jlc(UserInfoActivity userInfoActivity, Context context, String str, int i, ayb aybVar) {
        super(context, str, true, false, i, aybVar);
        this.F = (byte) 2;
        this.G = userInfoActivity;
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.F;
        UserInfoActivity userInfoActivity = this.G;
        switch (b) {
            case 0:
                userInfoActivity.g0(true);
                return;
            case 1:
                userInfoActivity.g0(true);
                return;
            default:
                userInfoActivity.g0(true);
                userInfoActivity.k0();
                return;
        }
    }

    public jlc(UserInfoActivity userInfoActivity, Context context, String str, ayb aybVar, byte b) {
        super(context, str, false, false, -1, aybVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
