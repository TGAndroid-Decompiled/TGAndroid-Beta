package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class mv8 extends ija {
    public final ProfileActivity Q2;

    public mv8(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = profileActivity;
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new is8(this, gl6Var, i, (byte) 15), 250L);
    }
}
