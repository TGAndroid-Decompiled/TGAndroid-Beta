package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uqa extends tna {
    public final e Q2;

    public uqa(Context context, String str, String str2, yxb yxbVar, e eVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new iy8(this.Q2, to6Var, i, (byte) 12), 100L);
    }
}
