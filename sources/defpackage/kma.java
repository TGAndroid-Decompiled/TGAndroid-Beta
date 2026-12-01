package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kma extends jja {
    public final e Q2;

    public kma(Context context, String str, String str2, atb atbVar, e eVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new z39(this.Q2, fl6Var, i, (byte) 9), 100L);
    }
}
