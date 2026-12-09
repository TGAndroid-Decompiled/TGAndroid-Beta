package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ppa extends nma {
    public final e Q2;

    public ppa(Context context, String str, String str2, iwb iwbVar, e eVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new qz8(this.Q2, wn6Var, i, (byte) 11), 100L);
    }
}
