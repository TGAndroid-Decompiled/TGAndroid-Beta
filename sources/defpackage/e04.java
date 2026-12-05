package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class e04 extends fla {
    public final p04 Q2;

    public e04(p04 p04Var, Context context, String str, String str2, hvb hvbVar) {
        super(context, null, str, false, str2, false, hvbVar);
        this.Q2 = p04Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        pl.f3(new qj7(this, lm6Var, i, (byte) 23), 100L);
    }
}
