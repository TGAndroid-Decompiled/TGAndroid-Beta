package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class jb3 extends rma {
    public final kb3 T2;

    public jb3(kb3 kb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = kb3Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new yw2(this, xo6Var, i), 250L);
    }
}
