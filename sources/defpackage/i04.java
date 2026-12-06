package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class i04 extends qla {
    public final t04 Q2;

    public i04(t04 t04Var, Context context, String str, String str2, nvb nvbVar) {
        super(context, null, str, false, str2, false, nvbVar);
        this.Q2 = t04Var;
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ul.f3(new wj7(this, qm6Var, i, (byte) 23), 100L);
    }
}
