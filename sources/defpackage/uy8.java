package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class uy8 extends rma {
    public final vy8 T2;

    public uy8(vy8 vy8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.T2 = vy8Var;
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        nm.i3(new fw8(this, xo6Var, i, (byte) 13), 250L);
    }
}
