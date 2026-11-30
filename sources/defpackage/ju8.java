package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class ju8 extends dia {
    public final ProfileActivity U2;

    public ju8(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = profileActivity;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hl.e3(new er8(this, ik6Var, i, (byte) 15), 250L);
    }
}
