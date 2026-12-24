package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class u09 extends tpa {
    public final v09 Q2;

    public u09(v09 v09Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = v09Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.h3(new d09(this, kp6Var, i, (byte) 4), 250L);
    }
}
