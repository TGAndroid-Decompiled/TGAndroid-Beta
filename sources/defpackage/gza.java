package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gza extends jwa {
    public final e T2;

    public gza(Context context, String str, String str2, z6c z6cVar, e eVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = eVar;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new v79(this.T2, jv6Var, i, (byte) 11), 100L);
    }
}
