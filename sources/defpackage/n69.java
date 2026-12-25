package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class n69 extends jwa {
    public final o69 T2;

    public n69(o69 o69Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = o69Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new x39(this, jv6Var, i, (byte) 13), 250L);
    }
}
