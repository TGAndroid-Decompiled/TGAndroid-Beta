package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class c54 extends jwa {
    public final m54 T2;

    public c54(m54 m54Var, Context context, String str, String str2, z6c z6cVar) {
        super(context, null, str, false, str2, false, z6cVar);
        this.T2 = m54Var;
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new gs7(this, jv6Var, i, (byte) 23), 100L);
    }
}
