package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fka extends dha {
    public final e U2;

    public fka(Context context, String str, String str2, wqb wqbVar, e eVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = eVar;
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        hm.d3(new p59(this.U2, zj6Var, i, (byte) 8), 100L);
    }
}
