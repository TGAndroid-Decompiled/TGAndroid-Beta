package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class mv8 extends zja {
    public final nv8 Q2;

    public mv8(nv8 nv8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = nv8Var;
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new ns8(this, bm6Var, i, (byte) 15), 250L);
    }
}
