package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class a09 extends wna {
    public final ProfileActivity Q2;

    public a09(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = profileActivity;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new zz8(this, wo6Var, i), 250L);
    }
}
