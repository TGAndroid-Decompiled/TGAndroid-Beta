package defpackage;

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class bk5 implements hm5 {
    public final yl5 a;

    public bk5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        boolean z = R instanceof ProfileActivity;
        yl5 yl5Var = this.a;
        if (z && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            yl5Var.dismiss();
            return;
        }
        int B0 = yl5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == hwc.h(yl5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        R.presentFragment(profileActivity, false, z2);
        yl5Var.dismiss();
    }
}
