package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class oe3 extends jxa {
    public final pe3 T2;

    public oe3(pe3 pe3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = pe3Var;
    }

    @Override
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        cn.h3(new a03(this, mv6Var, i), 250L);
    }
}
