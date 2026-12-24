package defpackage;

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class le5 implements sg5 {
    public final jg5 a;

    public le5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        boolean z = R instanceof ProfileActivity;
        jg5 jg5Var = this.a;
        if (z && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            jg5Var.dismiss();
            return;
        }
        int B0 = jg5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == znc.h(jg5Var.j1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        R.presentFragment(profileActivity, false, z2);
        jg5Var.dismiss();
    }
}
