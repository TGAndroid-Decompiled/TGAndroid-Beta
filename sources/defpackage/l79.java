package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class l79 extends jxa {
    public final m79 T2;

    public l79(m79 m79Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = m79Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new l49(this, mv6Var, i, (byte) 16), 250L);
    }
}
