package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ge3 extends bxa {
    public final he3 T2;

    public ge3(he3 he3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = he3Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        an.i3(new sz2(this, fv6Var, i), 250L);
    }
}
