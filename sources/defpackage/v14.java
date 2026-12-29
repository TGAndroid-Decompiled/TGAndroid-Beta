package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class v14 extends noa {
    public final f24 T2;

    public v14(f24 f24Var, Context context, String str, String str2, ule uleVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.T2 = f24Var;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        nm.i3(new qm7(this, sp6Var, i, (byte) 23), 100L);
    }
}
