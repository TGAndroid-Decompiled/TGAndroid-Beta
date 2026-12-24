package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class psa extends tpa {
    public final e Q2;

    public psa(Context context, String str, String str2, k0c k0cVar, e eVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = eVar;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        bm.h3(new b29(this.Q2, kp6Var, i, (byte) 11), 100L);
    }
}
