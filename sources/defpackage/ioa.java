package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ioa extends fla {
    public final e Q2;

    public ioa(Context context, String str, String str2, hvb hvbVar, e eVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = eVar;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        pl.f3(new a69(this.Q2, lm6Var, i, (byte) 9), 100L);
    }
}
