package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class n04 extends nma {
    public final y04 Q2;

    public n04(y04 y04Var, Context context, String str, String str2, iwb iwbVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = y04Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new cl7(this, wn6Var, i, (byte) 23), 100L);
    }
}
