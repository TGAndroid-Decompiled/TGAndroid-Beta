package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ela extends dia {
    public final e U2;

    public ela(Context context, String str, String str2, trb trbVar, e eVar) {
        super(context, null, str, false, str2, false, trbVar);
        this.U2 = eVar;
    }

    @Override
    public final void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        hl.e3(new o69(this.U2, ik6Var, i, (byte) 8), 100L);
    }
}
