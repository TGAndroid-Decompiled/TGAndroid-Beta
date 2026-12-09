package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class hy8 extends nma {
    public final iy8 Q2;

    public hy8(iy8 iy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = iy8Var;
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new kk8(this, wn6Var, i, (byte) 28), 250L);
    }
}
