package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class e6f extends px3 {
    public final byte I;
    public final UserInfoActivity J;

    public e6f(UserInfoActivity userInfoActivity, Context context, String str, int i, wie wieVar) {
        super(context, str, true, false, i, wieVar);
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

    public e6f(UserInfoActivity userInfoActivity, Context context, String str, wie wieVar, byte b) {
        super(context, str, false, false, -1, wieVar);
        this.I = b;
        this.J = userInfoActivity;
    }
}
