package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class d04 extends yja {
    public final o04 Q2;

    public d04(o04 o04Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = o04Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        ol.e3(new ej7(this, zl6Var, i, (byte) 23), 100L);
    }
}
