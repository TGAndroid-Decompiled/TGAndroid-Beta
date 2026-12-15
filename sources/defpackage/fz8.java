package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class fz8 extends wna {
    public final gz8 Q2;

    public fz8(gz8 gz8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = gz8Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new hl8(this, wo6Var, i), 250L);
    }
}
