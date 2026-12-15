package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ec3 extends qna {
    public final fc3 Q2;

    public ec3(fc3 fc3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = fc3Var;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new ty2(this, ro6Var, i), 250L);
    }
}
