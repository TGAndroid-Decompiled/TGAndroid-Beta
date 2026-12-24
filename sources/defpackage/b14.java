package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class b14 extends tpa {
    public final l14 Q2;

    public b14(l14 l14Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = l14Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.h3(new um7(this, kp6Var, i, (byte) 23), 100L);
    }
}
