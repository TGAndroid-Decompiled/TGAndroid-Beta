package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class l09 extends noa {
    public final m09 T2;

    public l09(m09 m09Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = m09Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new zw8(this, sp6Var, i, (byte) 18), 250L);
    }
}
