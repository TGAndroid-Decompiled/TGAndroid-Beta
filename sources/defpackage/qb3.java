package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class qb3 extends gma {
    public final rb3 Q2;

    public qb3(rb3 rb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = rb3Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        am.g3(new gx2(this, vn6Var, i), 250L);
    }
}
