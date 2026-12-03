package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class lv8 extends yja {
    public final mv8 Q2;

    public lv8(mv8 mv8Var, Activity activity, String str) {
        super(activity, null, str, false, null, false, null);
        this.Q2 = mv8Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        ol.e3(new ms8(this, zl6Var, i, (byte) 15), 250L);
    }
}
