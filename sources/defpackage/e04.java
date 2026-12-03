package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class e04 extends zja {
    public final p04 Q2;

    public e04(p04 p04Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = p04Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        pl.f3(new fj7(this, bm6Var, i, (byte) 23), 100L);
    }
}
