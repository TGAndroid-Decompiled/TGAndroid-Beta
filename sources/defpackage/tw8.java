package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class tw8 extends fla {
    public final uw8 Q2;

    public tw8(uw8 uw8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = uw8Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new ro8(this, lm6Var, i, (byte) 25), 250L);
    }
}
