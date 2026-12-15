package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class dz8 extends una {
    public final ez8 Q2;

    public dz8(ez8 ez8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = ez8Var;
    }

    @Override
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        bm.g3(new fl8(this, uo6Var, i), 250L);
    }
}
