package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class l04 extends gma {
    public final w04 Q2;

    public l04(w04 w04Var, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = w04Var;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        am.g3(new pk7(this, vn6Var, i, (byte) 23), 100L);
    }
}
