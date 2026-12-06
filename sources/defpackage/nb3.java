package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class nb3 extends qla {
    public final ob3 Q2;

    public nb3(ob3 ob3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ob3Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ul.f3(new dx2(this, qm6Var, i), 250L);
    }
}
