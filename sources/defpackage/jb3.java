package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class jb3 extends zja {
    public final kb3 Q2;

    public jb3(kb3 kb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = kb3Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new zw2(this, bm6Var, i), 250L);
    }
}
