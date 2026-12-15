package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class a14 extends tna {
    public final l14 Q2;

    public a14(l14 l14Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = l14Var;
    }

    @Override
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.g3(new pl7(this, to6Var, i, (byte) 23), 100L);
    }
}
