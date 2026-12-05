package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ib3 extends fla {
    public final jb3 Q2;

    public ib3(jb3 jb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = jb3Var;
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        pl.f3(new yw2(this, lm6Var, i), 250L);
    }
}
