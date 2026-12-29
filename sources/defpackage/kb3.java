package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class kb3 extends noa {
    public final lb3 T2;

    public kb3(lb3 lb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = lb3Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new zw2(this, sp6Var, i), 250L);
    }
}
