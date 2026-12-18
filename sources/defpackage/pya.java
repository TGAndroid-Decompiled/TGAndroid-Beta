package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class pya extends tva {
    public final e T2;

    public pya(Context context, String str, String str2, f6c f6cVar, e eVar) {
        super(context, null, str, false, str2, false, f6cVar);
        this.T2 = eVar;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cm.g3(new e59(this.T2, cu6Var, i, (byte) 12), 100L);
    }
}
