package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class kd3 extends tva {
    public final ld3 T2;

    public kd3(ld3 ld3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = ld3Var;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cm.g3(new xy2(this, cu6Var, i), 250L);
    }
}
