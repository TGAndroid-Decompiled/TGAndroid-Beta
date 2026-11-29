package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ra3 extends dha {
    public final sa3 U2;

    public ra3(sa3 sa3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = sa3Var;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hm.d3(new hw2(this, zj6Var, i), 250L);
    }
}
