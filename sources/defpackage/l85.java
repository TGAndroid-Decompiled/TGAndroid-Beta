package defpackage;

import android.os.Bundle;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class l85 implements qa5 {
    public final ha5 a;

    public l85(ha5 ha5Var) {
        this.a = ha5Var;
    }

    public final void a(GroupCallMessage groupCallMessage) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        boolean z = Q instanceof ProfileActivity;
        ha5 ha5Var = this.a;
        if (z && ((ProfileActivity) Q).a() == groupCallMessage.fromId) {
            ha5Var.dismiss();
            return;
        }
        int G0 = ha5Var.G0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z2 = true;
        if (groupCallMessage.fromId == pdc.h(ha5Var.n1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (G0 > 0 && G0 != Integer.MAX_VALUE) {
            z2 = false;
        }
        Q.presentFragment(profileActivity, false, z2);
        ha5Var.dismiss();
    }
}
