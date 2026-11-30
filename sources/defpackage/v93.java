package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class v93 extends dia {
    public final w93 U2;

    public v93(w93 w93Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.U2 = w93Var;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        hl.e3(new mv2(this, ik6Var, i), 250L);
    }
}
