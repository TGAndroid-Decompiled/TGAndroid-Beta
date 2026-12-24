package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class g0b extends jxa {
    public final e T2;

    public g0b(Context context, String str, String str2, h8c h8cVar, e eVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = eVar;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new s89(this.T2, mv6Var, i, (byte) 11), 100L);
    }
}
