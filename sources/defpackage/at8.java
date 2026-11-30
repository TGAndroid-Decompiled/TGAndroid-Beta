package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class at8 extends xga {
    public final ProfileActivity U2;

    public at8(ProfileActivity profileActivity, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.U2 = profileActivity;
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        gl.e3(new wp8(this, ej6Var, i, (byte) 14), 250L);
    }
}
