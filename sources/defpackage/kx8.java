package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class kx8 extends fla {
    public final ProfileActivity Q2;

    public kx8(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = profileActivity;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new ro8(this, lm6Var, i, (byte) 26), 250L);
    }
}
