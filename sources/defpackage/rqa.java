package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class rqa extends qna {
    public final e Q2;

    public rqa(Context context, String str, String str2, rxb rxbVar, e eVar) {
        super(context, null, str, false, str2, false, rxbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new i09(this.Q2, ro6Var, i, (byte) 11), 100L);
    }
}
