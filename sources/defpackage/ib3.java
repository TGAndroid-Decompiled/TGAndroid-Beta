package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class ib3 extends zja {
    public final jb3 Q2;

    public ib3(jb3 jb3Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = jb3Var;
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ol.e3(new yw2(this, am6Var, i), 250L);
    }
}
