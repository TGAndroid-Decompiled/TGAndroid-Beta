package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class e54 extends jxa {
    public final o54 T2;

    public e54(o54 o54Var, Context context, String str, String str2, h8c h8cVar) {
        super(context, null, str, false, str2, false, h8cVar);
        this.T2 = o54Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        cn.h3(new us7(this, mv6Var, i, (byte) 23), 100L);
    }
}
