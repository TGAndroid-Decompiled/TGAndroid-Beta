package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class c89 extends jxa {
    public final ProfileActivity T2;

    public c89(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.T2 = profileActivity;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new l49(this, mv6Var, i, (byte) 17), 250L);
    }
}
