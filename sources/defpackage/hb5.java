package defpackage;

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hb5 implements nd5 {
    public final ed5 a;

    public hb5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        boolean z = Q instanceof ProfileActivity;
        ed5 ed5Var = this.a;
        if (z && ((ProfileActivity) Q).a() == groupCallMessage.fromId) {
            ed5Var.dismiss();
            return;
        }
        int A0 = ed5Var.A0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == ygc.h(ed5Var.j1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (A0 > 0 && A0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        Q.presentFragment(profileActivity, false, z2);
        ed5Var.dismiss();
    }
}
