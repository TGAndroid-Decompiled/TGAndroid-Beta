package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class sb3 extends nma {
    public final tb3 Q2;

    public sb3(tb3 tb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = tb3Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new ix2(this, wn6Var, i), 250L);
    }
}
