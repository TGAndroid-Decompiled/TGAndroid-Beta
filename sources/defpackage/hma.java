package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hma extends fja {
    public final e Q2;

    public hma(Context context, String str, String str2, vsb vsbVar, e eVar) {
        super(context, null, str, false, str2, false, vsbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        gl.e3(new n79(this.Q2, fl6Var, i, (byte) 8), 100L);
    }
}
