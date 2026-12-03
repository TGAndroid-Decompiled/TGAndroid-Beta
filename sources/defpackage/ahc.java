package defpackage;

import android.content.Context;
import android.text.Editable;
import org.telegram.ui.UserInfoActivity;
public final class ahc extends bw3 {
    public final byte F;
    public final UserInfoActivity G;

    public ahc(UserInfoActivity userInfoActivity, Context context, String str, int i, rtb rtbVar) {
        super(context, str, true, false, i, rtbVar);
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

    public ahc(UserInfoActivity userInfoActivity, Context context, String str, rtb rtbVar, byte b) {
        super(context, str, false, false, -1, rtbVar);
        this.F = b;
        this.G = userInfoActivity;
    }
}
