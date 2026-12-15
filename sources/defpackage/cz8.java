package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class cz8 extends tna {
    public final dz8 Q2;

    public cz8(dz8 dz8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = dz8Var;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new el8(this, to6Var, i), 250L);
    }
}
