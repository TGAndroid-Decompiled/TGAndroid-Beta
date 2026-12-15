package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b14 extends wna {
    public final m14 Q2;

    public b14(m14 m14Var, Context context, String str, String str2, cyb cybVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.Q2 = m14Var;
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new sl7(this, wo6Var, i, (byte) 23), 100L);
    }
}
