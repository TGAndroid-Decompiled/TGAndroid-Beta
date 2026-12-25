package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class me3 extends jwa {
    public final ne3 T2;

    public me3(ne3 ne3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = ne3Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new yz2(this, jv6Var, i), 250L);
    }
}
