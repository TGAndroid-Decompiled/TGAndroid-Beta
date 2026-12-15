package defpackage;

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class be5 implements gg5 {
    public final xf5 a;

    public be5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        boolean z = Q instanceof ProfileActivity;
        xf5 xf5Var = this.a;
        if (z && ((ProfileActivity) Q).a() == groupCallMessage.fromId) {
            xf5Var.dismiss();
            return;
        }
        int A0 = xf5Var.A0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == ilc.h(xf5Var.j1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (A0 > 0 && A0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        Q.presentFragment(profileActivity, false, z2);
        xf5Var.dismiss();
    }
}
