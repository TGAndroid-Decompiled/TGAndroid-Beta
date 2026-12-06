package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class bx8 extends qla {
    public final cx8 Q2;

    public bx8(cx8 cx8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = cx8Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ul.f3(new yo8(this, qm6Var, i, (byte) 25), 250L);
    }
}
